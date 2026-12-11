package de.havox_design.aoc2026.day11

import kotlin.math.max
import kotlin.math.min

class Rule(
    val operation: (acc: Long) -> Long,
    val reverseOperation: (output: Long) -> Long,
    val range: LongRange,
) {
    fun execute(value: Long): Long {
        if (value in range) {
            return operation
                .invoke(value)
        }

        return value
    }

    fun reverse(output: LongRange): List<LongRange> {
        return listOf(
            range
                .complement()
                .rangeIntersect(output),
            reverseRange(output)
                .rangeIntersect(range)
        )
            .filter { !it.isEmpty() }
    }

    private fun reverseRange(output: LongRange): LongRange {
        val processA = reverseOperation(output.first)
        val processB = reverseOperation(output.last)

        if (processA <= processB) {
            return processA..processB
        }

        return processB..processA
    }

    companion object {
        const val GREATER_THEN = ">"
        const val LOWER_THEN = "<"
        const val MINUS = "-"
        const val PLUS = "+"

        val pattern = "acc = (acc|-?[0-9]+) ([+\\-]) (acc|-?[0-9]+)( if acc ([><]) (-?[0-9]+))?"
            .toRegex()

        fun fromString(line: String): Rule {
            val match = pattern.matchEntire(line) ?: error("Error parsing $line")
            val leftSide = match
                .groupValues[1]
                .toLongOrNull()
            val rightSide = match
                .groupValues[3]
                .toLongOrNull()

            require((leftSide != null).xor(rightSide != null)) { "Rule is not supported: $line" }

            val operator = when (match.groupValues[2]) {
                PLUS -> { a: Long, b: Long -> a + b }
                MINUS -> { a: Long, b: Long -> a - b }
                else -> error("Invalid parsing $line")
            }
            val operation = { acc: Long ->
                if (leftSide == null && rightSide != null) {
                    operator(acc, rightSide)
                } else if (rightSide == null && leftSide != null) {
                    operator(leftSide, acc)
                } else {
                    error("Unknown operation")
                }
            }
            val reverseOperation = { output: Long ->
                when {
                    leftSide == null
                            && match.groupValues[2] == PLUS -> {
                        output - rightSide!!
                    }

                    leftSide == null
                            && match.groupValues[2] == MINUS -> {
                        output + rightSide!!
                    }

                    rightSide == null
                            && match.groupValues[2] == PLUS -> {
                        output - leftSide!!
                    }

                    rightSide == null
                            && match.groupValues[2] == MINUS -> {
                        leftSide!! - output
                    }

                    else -> {
                        error("Unknown reverse operation")
                    }
                }
            }
            val hasCondition = match
                .groupValues[4]
                .isNotBlank()
            val range = if (hasCondition) {
                if (match.groupValues[5] == GREATER_THEN) {
                    (match.groupValues[6].toLong() + 1..Long.MAX_VALUE)
                } else if (match.groupValues[5] == LOWER_THEN) {
                    Long.MIN_VALUE..<match.groupValues[6].toLong()
                } else {
                    error("Invalid condition $line")
                }
            } else {
                Long.MIN_VALUE..Long.MAX_VALUE
            }

            return Rule(
                operation = operation,
                reverseOperation = reverseOperation,
                range = range
            )
        }
    }
}

private fun LongRange.complement(): LongRange {
    return when {
        first == Long.MIN_VALUE
                && last == Long.MAX_VALUE -> {
            LongRange.EMPTY
        }

        first == Long.MIN_VALUE -> {
            last + 1..Long.MAX_VALUE
        }

        last == Long.MAX_VALUE -> {
            Long.MIN_VALUE..<first
        }

        else -> error("Invalid range")
    }
}

private fun LongRange.rangeIntersect(other: LongRange): LongRange {
    return max(first, other.first)..min(last, other.last)
}