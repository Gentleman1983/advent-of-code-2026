package de.havox_design.aoc2026.day09

import de.havox_design.aoc.utils.kotlin.model.positions.position_2d.Position2d

class PeacefulParlor(private var filename: String) {
    private val data = getResourceAsText(filename)
        .toGrid()
    private val connections = mapOf(
        VERTICAL_TRACE to setOf(Direction.UP, Direction.DOWN),
        HORIZONTAL_TRACE to setOf(Direction.LEFT, Direction.RIGHT),
        F_TRACE to setOf(Direction.DOWN, Direction.RIGHT),
        SEVEN_TRACE to setOf(Direction.DOWN, Direction.LEFT),
        L_TRACE to setOf(Direction.UP, Direction.RIGHT),
        J_TRACE to setOf(Direction.UP, Direction.LEFT),
    )
    private val costs = mapOf(
        VERTICAL_TRACE to 2L,
        HORIZONTAL_TRACE to 3L,
        F_TRACE to 5L,
        SEVEN_TRACE to 7L,
        L_TRACE to 11L,
        J_TRACE to 13L,
    )

    fun processPart1(): Any =
        solve(data)

    fun processPart2(): Any =
        0

    private fun solve(grid: Grid<Char>) =
        possibilities(grid)
            .also { propPossibilities(it) }
            .entries
            .sumOf { [point, options] ->
                if (options.size != 1) {
                    return@sumOf 0L
                }

                val tile = connections
                    .entries
                    .firstOrNull { it.value == options.single() }
                    ?.key
                    ?: return@sumOf 0L
                val positionFactor = 1L + point.y + 1000L * point.x

                costs.getValue(tile) * positionFactor
            }

    private fun possibilities(grid: Grid<Char>) =
        grid
            .points
            .associateWith { point ->
                when (val tile = grid[point]) {
                    OBSTRUCTION -> setOf(emptySet())
                    DAMAGED_TRACE -> connections.values.toSet()
                    else -> setOf(connections.getValue(tile))
                }
                    .toMutableSet()
            }
            .toMutableMap()

    private fun propPossibilities(possible: MutableMap<Position2d<Int>, MutableSet<Set<Direction>>>) {
        var changed = true

        while (changed) {
            changed = false

            possible
                .forEach { [point, options] ->
                    Direction
                        .sides
                        .forEach { dir ->
                            val neighborOptions = possible[point + dir] ?: setOf(emptySet())
                            val valid = options
                                .filter { shape ->
                                    neighborOptions
                                        .any { s ->
                                            (dir in shape) == (dir.opposite in s)
                                        }
                                }

                            if (valid.size != options.size) {
                                options.retainAll(valid.toSet())
                                changed = true
                            }
                        }
                }
        }
    }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()

    companion object {
        private const val DAMAGED_TRACE = '.'
        private const val F_TRACE = 'F'
        private const val HORIZONTAL_TRACE = '-'
        private const val J_TRACE = 'J'
        private const val L_TRACE = 'L'
        private const val OBSTRUCTION = '#'
        private const val SEVEN_TRACE = '7'
        private const val VERTICAL_TRACE = '|'
    }
}
