package de.havox_design.aoc2026.day02

import de.havox_design.aoc.utils.kotlin.helpers.tests.shouldBe
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class FulminatingFarmlandTest {

    @ParameterizedTest
    @MethodSource("getDataForTestProcessPart1")
    fun testProcessPart1(filename: String, expectedResult: Int) =
        FulminatingFarmland(filename).processPart1().shouldBe(expectedResult)

    @ParameterizedTest
    @MethodSource("getDataForTestProcessPart2")
    fun testProcessPart2(filename: String, expectedResult: Int) =
        FulminatingFarmland(filename).processPart2().shouldBe(expectedResult)

    companion object {
        @JvmStatic
        private fun getDataForTestProcessPart1(): Stream<Arguments> =
            Stream.of(
                Arguments.of("de/havox_design/aoc2026/day02/day02part1sample1.txt", 16),
                Arguments.of("de/havox_design/aoc2026/day02/day02part1sample2.txt", 11),
                Arguments.of("de/havox_design/aoc2026/day02/day02part1sample3.txt", 30),
                Arguments.of("de/havox_design/aoc2026/day02/day02part1sample4.txt", 35)
            )

        @JvmStatic
        private fun getDataForTestProcessPart2(): Stream<Arguments> =
            Stream.of(
                Arguments.of("de/havox_design/aoc2026/day02/day02part2sample1.txt", 32),
                Arguments.of("de/havox_design/aoc2026/day02/day02part2sample2.txt", 33),
                Arguments.of("de/havox_design/aoc2026/day02/day02part2sample3.txt", 55),
                Arguments.of("de/havox_design/aoc2026/day02/day02part2sample4.txt", 103)
            )
    }
}
