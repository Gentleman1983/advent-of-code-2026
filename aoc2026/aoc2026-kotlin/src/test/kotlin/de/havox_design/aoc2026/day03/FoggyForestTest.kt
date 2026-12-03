package de.havox_design.aoc2026.day03

import de.havox_design.aoc.utils.kotlin.helpers.tests.shouldBe
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class FoggyForestTest {

    @ParameterizedTest
    @MethodSource("getDataForTestProcessPart1")
    fun testProcessPart1(filename: String, expectedResult: Int) =
        FoggyForest(filename).processPart1().shouldBe(expectedResult)

    @ParameterizedTest
    @MethodSource("getDataForTestProcessPart2")
    fun testProcessPart2(filename: String, expectedResult: Int) =
        FoggyForest(filename).processPart2().shouldBe(expectedResult)

    companion object {
        @JvmStatic
        private fun getDataForTestProcessPart1(): Stream<Arguments> =
            Stream.of(
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample01.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample02.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample03.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample04.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample05.txt", 2),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample06.txt", 2),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample07.txt", 2),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample08.txt", 2),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample09.txt", 5),
                Arguments.of("de/havox_design/aoc2026/day03/day03part1sample10.txt", 30)
            )

        @JvmStatic
        private fun getDataForTestProcessPart2(): Stream<Arguments> =
            Stream.of(
                Arguments.of("de/havox_design/aoc2026/day03/day03part2sample01.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day03/day03part2sample02.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day03/day03part2sample03.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day03/day03part2sample04.txt", 1),
                Arguments.of("de/havox_design/aoc2026/day03/day03part2sample05.txt", 6),
                Arguments.of("de/havox_design/aoc2026/day03/day03part2sample06.txt", 6),
                Arguments.of("de/havox_design/aoc2026/day03/day03part2sample07.txt", 5),
                Arguments.of("de/havox_design/aoc2026/day03/day03part2sample08.txt", 196)
            )
    }
}
