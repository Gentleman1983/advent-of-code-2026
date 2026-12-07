package de.havox_design.aoc2026.day07

sealed interface Command {
    data class Location(val x: Int, val y: Int) : Command
    data class Distance(val xOffset: Int, val yOffset: Int, val target: String) : Command
    data class Between(val a: String, val b: String) : Command
    data class Mirror(val a: String, val b: String): Command
}
