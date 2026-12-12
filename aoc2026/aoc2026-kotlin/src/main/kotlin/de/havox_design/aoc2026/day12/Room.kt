package de.havox_design.aoc2026.day12

import de.havox_design.aoc.utils.kotlin.model.coordinates.coordinate.Coordinate

data class Room(
    val name: String, val mundane: Map<Coordinate, Char>, val recursive: Map<Coordinate, Char>
)