package de.havox_design.aoc2026.day06

import de.havox_design.aoc.utils.kotlin.helpers.tests.shouldBe
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import kotlin.Int
import kotlin.collections.Map
import kotlin.collections.mapOf

class ObscuredAirfieldTest {

    @ParameterizedTest
    @MethodSource("getDataForTestProcessPart1")
    fun testProcessPart1(filename: String, expectedResult: Int) =
        ObscuredAirfield(filename).processPart1().shouldBe(expectedResult)

    @ParameterizedTest
    @MethodSource("getDataForTestProcessPart2")
    fun testProcessPart2(
        filename: String,
        expectedResult: String,
        target: Int,
        knownCoordinates: Map<Int, Pair<Int, Int>>
    ) =
        ObscuredAirfield(filename)
            .processPart2(target = target, knownCoordinates = knownCoordinates)
            .shouldBe(expectedResult)

    companion object {
        @JvmStatic
        private fun getDataForTestProcessPart1(): Stream<Arguments> =
            Stream.of(
                Arguments.of("de/havox_design/aoc2026/day06/day06sample.txt", 6)
            )

        @JvmStatic
        private fun getDataForTestProcessPart2(): Stream<Arguments> =
            Stream.of(
                Arguments.of(
                    "de/havox_design/aoc2026/day06/day06sample.txt", "12,22", 7, mapOf(
                        1 to (11 to 20),
                        2 to (10 to 22),
                        3 to (12 to 20)
                    )
                )
            )
    }
}
