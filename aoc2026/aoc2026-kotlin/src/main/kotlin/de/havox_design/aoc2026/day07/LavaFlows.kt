package de.havox_design.aoc2026.day07

class LavaFlows(private var filename: String) {
    private val data = getResourceAsText(filename)
    private val commands = data
        .parseCommands()

    fun processPart1(): Any {
        return commands
            .solve(SHOVEL)
            .let { (val first, val second) ->
                "$first,$second"
            }
    }

    fun processPart2(): Any {
        require(commands.entries.sumOf { it.value.size } == data.size)

        return commands
            .solve(X)
            .let { (val first, val second) ->
                "$first,$second"
            }
    }

    private fun Map<String, List<Command>>.solve(
        target: String,
        cache: MutableMap<String, Pair<Int, Int>> = mutableMapOf()
    ): Pair<Int, Int> {
        val queue = ArrayDeque<Pair<String, Command>>()

        queue
            .addAll(this.entries.flatMap { (key, value) -> value.map { (key to it) } }
            .flatMap { it.createAllResolutions() })

        var loopDetection: Pair<String, Command>? = null

        while (queue.isNotEmpty()) {
            val [item, command] = queue.removeFirst()

            if (loopDetection == item to command) {
                break
            }

            if (loopDetection == null) {
                loopDetection = item to command
            }

            when (command) {
                is Command.Location -> {
                    val newValue = command.x to command.y

                    cache
                        .printMismatch(item, newValue)
                    cache[item] = newValue
                    loopDetection = null
                }

                is Command.Between -> {
                    if (command.a in cache && command.b in cache) {
                        (val first, val second) = cache[command.a]!!
                        (val first1 = first, val second1 = second) = cache[command.b]!!
                        val newValue =
                            (first + ((first1 - first) / 2)) to second + ((second1 - second) / 2)

                        cache
                            .printMismatch(item, newValue)
                        cache[item] = newValue
                        loopDetection = null
                    } else {
                        queue
                            .add(item to command)
                    }
                }

                is Command.Distance -> {
                    // lookup and add to cache
                    val cacheTarget = cache[command.target]

                    if (cacheTarget != null) {
                        val newValue = cacheTarget.first + command.xOffset to cacheTarget.second + command.yOffset

                        cache
                            .printMismatch(item, newValue)
                        cache[item] = newValue
                        loopDetection = null
                    } else {
                        queue
                            .add(item to command)
                    }
                }

                is Command.Mirror -> {
                    val cacheA = cache[command.a]
                    val cacheB = cache[command.b]

                    if (cacheA != null && cacheB != null) {
                        if (item in cache) {
                            loopDetection = null
                            continue
                        }

                        val newValue =
                            cacheB.first + (cacheB.first - cacheA.first) to cacheB.second + (cacheB.second - cacheA.second)

                        cache
                            .printMismatch(item, newValue)
                        cache[item] = newValue
                        loopDetection = null
                    } else {
                        queue
                            .add(item to command)
                    }
                }
            }
        }

        return cache[target]
            ?: if (cache.size > 30) {
                solveForUnknown(target, cache)
            } else {
                0 to 0
            }
    }

    private fun Map<String, List<Command>>.solveForUnknown(
        target: String,
        cache: MutableMap<String, Pair<Int, Int>>
    ): Pair<Int, Int> {
        val fullMap = mutableMapOf<String, MutableList<Pair<String, Command>>>()

        entries
            .forEach { [key, commands] ->
                commands
                    .forEach { command ->
                        when (command) {
                            is Command.Location -> {
                                fullMap
                                    .computeIfAbsent(key) { mutableListOf() }
                                    .add(key to command)
                            }

                            is Command.Distance -> {
                                fullMap
                                    .computeIfAbsent(key) { mutableListOf() }
                                    .add(key to command)
                                fullMap
                                    .computeIfAbsent(command.target) { mutableListOf() }
                                    .add(key to command)
                            }

                            is Command.Between -> {
                                fullMap
                                    .computeIfAbsent(key) { mutableListOf() }
                                    .add(key to command)
                                fullMap
                                    .computeIfAbsent(command.a) { mutableListOf() }
                                    .add(key to command)
                                fullMap
                                    .computeIfAbsent(command.b) { mutableListOf() }
                                    .add(key to command)
                            }

                            is Command
                            .Mirror -> {
                                error("Should not be there")
                            }
                        }
                    }
            }

        val unknowns = mutableSetOf<String>()
        val queue = ArrayDeque<String>()

        queue
            .add(target)

        val visited = mutableSetOf<Pair<String, Command>>()

        while (queue.isNotEmpty()) {
            val current = queue
                .removeFirst()

            if (current in cache) {
                continue
            }

            unknowns
                .add(current)

            val commands = fullMap[current]!!

            commands
                .forEach { command ->
                    if (visited.add(command)) {
                        val relation = command
                            .getRelation()

                        queue
                            .addAll(relation)
                    }
                }
        }

        val columnIndex = unknowns
            .sorted()
            .mapIndexed { index, variable ->
                variable to index
            }
            .toMap()

        val rows = visited
            .map { [item, command] ->
                when (command) {
                    is Command.Between -> {
                        val coefficients = LongArray(unknowns.size) { 0 }

                        val [x, y] = if (item in cache) {
                            coefficients[columnIndex[command.a]!!] = -1
                            coefficients[columnIndex[command.b]!!] = -1
                            -2 * cache[item]!!.first to -2 * cache[item]!!.second
                        } else if (command.a in cache) {
                            coefficients[columnIndex[item]!!] = 2
                            coefficients[columnIndex[command.b]!!] = -1
                            cache[command.a]!!.first to cache[command.a]!!.second
                        } else if (command.b in cache) {
                            coefficients[columnIndex[item]!!] = 2
                            coefficients[columnIndex[command.a]!!] = -1
                            cache[command.b]!!.first to cache[command.b]!!.second
                        } else {
                            coefficients[columnIndex[item]!!] = 2
                            coefficients[columnIndex[command.a]!!] = -1
                            coefficients[columnIndex[command.b]!!] = -1
                            0 to 0
                        }

                        EliminationRow(
                            coefficients = coefficients,
                            x = x
                                .toLong(),
                            y = y
                                .toLong()
                        )
                    }

                    is Command.Distance -> {
                        val coefficients = LongArray(unknowns.size) { 0 }

                        val [x, y] = if (item in cache) {
                            coefficients[columnIndex[command.target]!!] = -1
                            cache[item]!!
                                .let { [x, y] ->
                                    command.xOffset - x to command.yOffset - y
                                }
                        } else if (command.target in cache) {
                            coefficients[columnIndex[item]!!] = 1
                            cache[command.target]!!
                                .let { [x, y] ->
                                    command.xOffset + x to command.yOffset + y
                                }
                        } else {
                            coefficients[columnIndex[item]!!] = 1
                            coefficients[columnIndex[command.target]!!] = -1
                            command.xOffset to command.yOffset
                        }

                        EliminationRow(
                            coefficients = coefficients,
                            x = x
                                .toLong(),
                            y = y
                                .toLong()
                        )
                    }

                    is Command.Location -> error("Cannot occur")
                    is Command.Mirror -> error("Cannot occur")
                }
            }
            .toTypedArray()

        var pivotRow = 0
        val freeVariables = mutableListOf<Int>()

        columnIndex
            .forEach { [_, index] ->
            val nonZeroRow = (pivotRow..(rows.lastIndex))
                .firstOrNull {
                    rows[it].coefficients[index] != 0L
                }
            if (nonZeroRow != null) {
                val tmp = rows[pivotRow]

                rows[pivotRow] = rows[nonZeroRow]
                rows[nonZeroRow] = tmp
                rows
                    .forEachIndexed { rowIndex, row ->
                        if (rowIndex != pivotRow) {
                            row
                                .multiplyPivot(rows[pivotRow], index)

                            val gcd = buildList {
                                addAll(row.coefficients.toList())
                                add(row.x)
                                add(row.y)
                            }
                                .gcd()

                            if (gcd != 0L) {
                                row
                                    .coefficients
                                    .forEachIndexed { cIndex, _ ->
                                        row.coefficients[cIndex] /= gcd
                                    }
                                row.x /= gcd
                                row.y /= gcd
                            }
                        }
                    }

                pivotRow++
            } else {
                freeVariables += index
            }
        }

        val xColumnIndex = columnIndex[target]!!
        (val coefficients, val x1 = x, val y1 = y) = rows
            .first {
                it.coefficients[xColumnIndex] != 0L
            }

        require(coefficients.count { lng -> lng != 0L } == 1)

        val coefficient = coefficients[xColumnIndex]

        return ((x1 / coefficient).toInt() to (y1 / coefficient).toInt())
            .takeIf { [x, y] ->
            x * coefficient == x1 && y * coefficient == y1
        } ?: error("Off by a bit")
    }

    private fun List<Long>.gcd(): Long {
        require(isNotEmpty()) { "List must not be empty" }

        var result = this[0]

        for (i in 1..lastIndex) {
            var num1 = result
            var num2 = this[i]

            while (num2 != 0L) {
                val temp = num2

                num2 = num1 % num2
                num1 = temp
            }
            result = num1
        }

        return result
    }

    private fun Pair<String, Command>.createAllResolutions(): List<Pair<String, Command>> {
        val [item, command] = this

        return when (command) {
            is Command.Location -> {
                listOf(this)
            }

            is Command.Between -> {
                listOf(
                    this,
                    command.a to Command.Mirror(command.b, item),
                    command.b to Command.Mirror(command.a, item),
                )
            }

            is Command.Distance -> {
                listOf(
                    this,
                    command.target to Command.Distance(-command.xOffset, -command.yOffset, item)
                )
            }

            is Command.Mirror -> {
                error("Should not happen")
            }
        }
    }

    private fun Map<String, Pair<Int, Int>>.printMismatch(item: String, value: Pair<Int, Int>) {
        if (item in this) {
            if (value != this[item]) {
                println("Item $item already in cache!!!! with value ${this[item]} and replaced with $value")
            }
        }
    }

    private fun String.parseCommand(): Pair<String, Command> {
        return when {
            this
                .contains(IS_AT) -> {
                LOCATION_PATTERN
                    .toRegex()
                    .matchEntire(this)!!
                    .destructured
                    .let { [item, x, y] ->
                        item to Command.Location(x.toInt(), y.toInt())
                    }
            }

            this
                .contains(FROM) -> {
                DISTANCE_PATTERN
                    .toRegex()
                    .matchEntire(this)!!
                    .destructured
                    .let { [item, offsetX, offsetY, target] ->
                        item to Command.Distance(offsetX.toInt(), offsetY.toInt(), target)
                    }
            }

            this
                .contains(BETWEEN) -> {
                BETWEEN_PATTERN
                    .toRegex()
                    .matchEntire(this)!!
                    .destructured.let { [item, a, b] ->
                        item to Command.Between(a, b)
                    }
            }

            else -> error("Unknown command")
        }
    }

    private fun Pair<String, Command>.getRelation(): Set<String> {
        val [item, command] = this
        return when (command) {
            is Command.Between -> setOf(item, command.a, command.b)
            is Command.Distance -> setOf(item, command.target)
            is Command.Location -> emptySet()
            is Command.Mirror -> setOf(item, command.a, command.b)
        }
    }

    private fun List<String>.parseCommands(): Map<String, List<Command>> =
        map { it.parseCommand() }
            .groupBy { it.first }
            .mapValues { [_, value] ->
                value
                    .map { it.second }
            }

    private fun getResourceAsText(path: String): List<String> =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLines()

    companion object {
        const val BETWEEN = "between"
        const val BETWEEN_PATTERN = "([A-Z]+) is between ([A-Z]+) and ([A-Z]+)"
        const val DISTANCE_PATTERN = "([A-Z]+) is ([+\\-]\\d+),([+\\-]\\d+) from ([A-Z]+)"
        const val FROM = "from"
        const val IS_AT = "is at"
        const val LOCATION_PATTERN = "([A-Z]+) is at (\\d+),(\\d+)"
        const val SHOVEL = "SHOVEL"
        const val X = "X"
    }
}
