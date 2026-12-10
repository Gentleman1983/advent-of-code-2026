package de.havox_design.aoc2026.day10

import de.havox_design.aoc.utils.kotlin.model.positions.position_2d.Position2d

data class QueueData(
    val positions: List<Position2d<Int>>,
    val length: Long,
    val heuristic: Int,
)
