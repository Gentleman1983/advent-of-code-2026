package de.havox_design.aoc2026.day11

import kotlin.math.max

class SprawlingWarehouse(private var filename: String) {
    private val data = getResourceAsText(filename)
        .map { line ->
            Rule
                .fromString(line)
        }

    fun processPart1(): Any =
        data
            .computeFor(ITEM_NUMBER)

    fun processPart2(): Any =
        data
            .findFor(ITEM_NUMBER)
            .sumOf {
                (it.last - it.first) + 1
            }

    private fun List<Rule>.computeFor(start: Long): Long =
        fold(start) { acc, rule ->
            rule
                .execute(acc)
        }

    private fun List<Rule>.findFor(end: Long): List<LongRange> =
        reversed()
            .fold(listOf(end..end)) { acc, rule ->
                acc
                    .flatMap { rule.reverse(it) }
                    .merge()
            }

    private fun List<LongRange>.merge(): List<LongRange> {
        if (isEmpty()) {
            return emptyList()
        }

        val ranges = this
            .sortedBy { it.first }
        val result = mutableListOf<LongRange>()
        var current = ranges
            .first()

        ranges
            .drop(1)
            .forEach { other ->
                if (other.first in current || other.first == current.last + 1) {
                    current = current.first..max(current.last, other.last)
                } else {
                    result.add(current)
                    current = other
                }
            }

        result
            .add(current)

        return result
    }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()

    companion object {
        const val ITEM_NUMBER = 2026L
    }
}
