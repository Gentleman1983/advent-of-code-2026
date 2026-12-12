package de.havox_design.aoc2026

import de.havox_design.aoc.utils.kotlin.helpers.AocMainClassHelper
import de.havox_design.aoc2026.day01.DustyShed
import de.havox_design.aoc2026.day02.FulminatingFarmland
import de.havox_design.aoc2026.day03.FoggyForest
import de.havox_design.aoc2026.day04.PerilousPier
import de.havox_design.aoc2026.day05.RhythmicFactory
import de.havox_design.aoc2026.day06.ObscuredAirfield
import de.havox_design.aoc2026.day07.LavaFlows
import de.havox_design.aoc2026.day08.WordPass
import de.havox_design.aoc2026.day09.PeacefulParlor
import de.havox_design.aoc2026.day10.IcyExpanse
import de.havox_design.aoc2026.day11.SprawlingWarehouse
import de.havox_design.aoc2026.day12.UnfathomableWorkshop
import de.havox_design.aoc2026.day13.Day13
import de.havox_design.aoc2026.day14.Day14
import de.havox_design.aoc2026.day15.Day15
import de.havox_design.aoc2026.day16.Day16
import de.havox_design.aoc2026.day17.Day17
import de.havox_design.aoc2026.day18.Day18
import de.havox_design.aoc2026.day19.Day19
import de.havox_design.aoc2026.day20.Day20
import de.havox_design.aoc2026.day21.Day21
import de.havox_design.aoc2026.day22.Day22
import de.havox_design.aoc2026.day23.Day23
import de.havox_design.aoc2026.day24.Day24
import de.havox_design.aoc2026.day25.Day25


class MainClass : AocMainClassHelper {
    override fun getYear(): Int = 2026

    override fun processYear(args: Array<String>) {
        val daysSelected = args
            .any { argument -> argument.startsWith("day") }

        var day = 1
        day(
            getDayString(day),
            DustyShed(getFileName(day))::processPart1,
            DustyShed(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 2
        day(
            getDayString(day),
            FulminatingFarmland(getFileName(day))::processPart1,
            FulminatingFarmland(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 3
        day(
            getDayString(day),
            FoggyForest(getFileName(day))::processPart1,
            FoggyForest(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 4
        day(
            getDayString(day),
            PerilousPier(getFileName(day))::processPart1,
            PerilousPier(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 5
        day(
            getDayString(day),
            RhythmicFactory(getFileName(day))::processPart1,
            RhythmicFactory(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 6
        day(
            getDayString(day),
            ObscuredAirfield(getFileName(day))::processPart1,
            ObscuredAirfield(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 7
        day(
            getDayString(day),
            LavaFlows(getFileName(day))::processPart1,
            LavaFlows(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 8
        day(
            getDayString(day),
            WordPass(getFileName(day))::processPart1,
            WordPass(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 9
        day(
            getDayString(day),
            PeacefulParlor(getFileName(day))::processPart1,
            PeacefulParlor(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 10
        day(
            getDayString(day),
            IcyExpanse(getFileName(day))::processPart1,
            IcyExpanse(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 11
        day(
            getDayString(day),
            SprawlingWarehouse(getFileName(day))::processPart1,
            SprawlingWarehouse(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 12
        day(
            getDayString(day),
            UnfathomableWorkshop(getFileName(day))::processPart1,
            UnfathomableWorkshop(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 13
        day(
            getDayString(day),
            Day13(getFileName(day))::processPart1,
            Day13(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 14
        day(
            getDayString(day),
            Day14(getFileName(day))::processPart1,
            Day14(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 15
        day(
            getDayString(day),
            Day15(getFileName(day))::processPart1,
            Day15(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 16
        day(
            getDayString(day),
            Day16(getFileName(day))::processPart1,
            Day16(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 17
        day(
            getDayString(day),
            Day17(getFileName(day))::processPart1,
            Day17(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 18
        day(
            getDayString(day),
            Day18(getFileName(day))::processPart1,
            Day18(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 19
        day(
            getDayString(day),
            Day19(getFileName(day))::processPart1,
            Day19(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 20
        day(
            getDayString(day),
            Day20(getFileName(day))::processPart1,
            Day20(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 21
        day(
            getDayString(day),
            Day21(getFileName(day))::processPart1,
            Day21(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 22
        day(
            getDayString(day),
            Day22(getFileName(day))::processPart1,
            Day22(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 23
        day(
            getDayString(day),
            Day23(getFileName(day))::processPart1,
            Day23(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 24
        day(
            getDayString(day),
            Day24(getFileName(day))::processPart1,
            Day24(getFileName(day))::processPart2,
            daysSelected,
            args
        )

        day = 25
        day(
            getDayString(day),
            Day25(getFileName(day))::processPart1,
            Day25(getFileName(day))::processPart2,
            daysSelected,
            args
        )
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val instance = MainClass()
            instance.processYear(args)
        }
    }
}
