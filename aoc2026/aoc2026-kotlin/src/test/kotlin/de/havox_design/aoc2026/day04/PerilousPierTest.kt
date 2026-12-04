package de.havox_design.aoc2026.day04

import de.havox_design.aoc.utils.kotlin.helpers.tests.shouldBe
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class PerilousPierTest {

    @ParameterizedTest
    @MethodSource("getDataForTestProcessPart1")
    fun testProcessPart1(filename: String, expectedResult: Int) =
        PerilousPier(filename).processPart1().shouldBe(expectedResult)

    @ParameterizedTest
    @MethodSource("getDataForTestProcessPart2")
    fun testProcessPart2(filename: String, expectedResult: Int) =
        PerilousPier(filename).processPart2().shouldBe(expectedResult)

    companion object {
        @JvmStatic
        private fun getDataForTestProcessPart1(): Stream<Arguments> =
            Stream.of(
                Arguments.of("de/havox_design/aoc2026/day04/day04part1sample1.txt", 16),
                Arguments.of("de/havox_design/aoc2026/day04/day04part1sample2.txt", 3),
                Arguments.of("de/havox_design/aoc2026/day04/day04part1sample3.txt", 2),
                Arguments.of("de/havox_design/aoc2026/day04/day04part1sample4.txt", 5),
                Arguments.of("de/havox_design/aoc2026/day04/day04part1sample5.txt", 4),
                Arguments.of("de/havox_design/aoc2026/day04/day04part1sample6.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day04/day04part1sample7.txt", 1)
            )

        @JvmStatic
        private fun getDataForTestProcessPart2(): Stream<Arguments> =
            Stream.of(
                Arguments.of("de/havox_design/aoc2026/day04/day04part2sample1.txt", 16),
                Arguments.of("de/havox_design/aoc2026/day04/day04part2sample2.txt", 16),
                Arguments.of("de/havox_design/aoc2026/day04/day04part2sample3.txt", 16)
            )
    }
}
