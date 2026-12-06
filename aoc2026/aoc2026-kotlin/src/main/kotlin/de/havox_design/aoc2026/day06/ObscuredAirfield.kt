package de.havox_design.aoc2026.day06

class ObscuredAirfield(private var filename: String) {
    private val data = LightingSystem
        .parse(getResourceAsText(filename))

    fun processPart1(): Any =
        data
            .corners
            .map { data.distancesFrom(it) }
            .reduce { acc, pairs ->
                acc.intersect(pairs)
            }
            .single()
            .first

    fun processPart2(
        target: Int = 2026,
        knownCoordinates: Map<Int, Pair<Int, Int>> = mapOf(
            1 to (47 to 30),
            2 to (29 to 59),
            3 to (56 to 35)
        )
    ): Any {
        val corner = data
            .corners
            .first()
        val distancesA = data
            .distancesFrom(corner)
            .toMap()
        val adjacentCorner = data
            .corners
            .filter { it != corner }
            .minBy { distancesA.getValue(it) }
        val distancesB = data
            .distancesFrom(adjacentCorner)
            .toMap()
        val sideLength = distancesA
            .getValue(adjacentCorner)

        fun coordinates(id: Int): Pair<Int, Int> {
            val distanceA = distancesA
                .getValue(id)
            val distanceB = distancesB
                .getValue(id)
            val x = (distanceA - distanceB + sideLength) / 2

            return x to (distanceA - x)
        }

        val reference = knownCoordinates
            .entries
            .first()

        val orientations = listOf(false, true)
            .flatMap { swap ->
            listOf(-1, 1)
                .flatMap { signX ->
                listOf(-1, 1)
                    .map { signY ->
                    { (val x = first, val y = second): Pair<Int, Int> ->

                        if (swap) {
                            signX * y to signY * x
                        }
                        else {
                            signX * x to signY * y
                        }
                    }
                }
            }
        }

        val results = orientations
            .mapNotNull { orient ->
            val [referenceX, referenceY] = orient(coordinates(reference.key))
            val offsetX = reference.value.first - referenceX
            val offsetY = reference.value.second - referenceY

            fun positioned(id: Int): Pair<Int, Int> {
                val [x, y] = orient(coordinates(id))
                return (x + offsetX) to (y + offsetY)
            }

            if (knownCoordinates.all { [id, point] -> positioned(id) == point }) {
                positioned(target)
            }
            else {
                null
            }
        }

        val [x, y] = results
            .single()
        return "$x,$y"
    }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()
}
