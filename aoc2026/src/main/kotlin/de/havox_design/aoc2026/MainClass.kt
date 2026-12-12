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
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val instance = MainClass()
            instance.processYear(args)
        }
    }
}
