package de.havox_design.aoc2026.day05

class RhythmicFactory(private var filename: String) {
    private val data = Button
        .parseButtons(getResourceAsText(filename))

    fun processPart1(): Any {
        val combinations = data
            .flatMap { a ->
                data
                    .flatMap { b ->
                        data
                            .map { c ->
                                listOf(a, b, c)
                            }
                    }
            }
        val values = combinations
            .map(::executeSequence)
            .toSet()

        return values
            .sum()
    }

    fun processPart2(): Any {
        val values = mutableSetOf<Long>(0L)
        var oldSize: Int

        do {
            oldSize = values
                .size
            val newValues =
                values
                    .flatMap { value ->
                        data
                            .map { button ->
                                Button
                                    .executeButton(button, value)
                            }
                    }
                    .filter { it <= 9999 }
            values
                .addAll(newValues)
        } while (values.size != oldSize)

        return values
            .sum()
    }

    fun executeSequence(buttons: List<Button>, initialValue: Long = 0): Long {
        return buttons
            .fold(initialValue) { acc, button ->
                Button
                    .executeButton(button, acc)
            }
    }

    private fun getResourceAsText(path: String): String =
        this
            .javaClass
            .classLoader
            .getResourceAsStream(path)!!
            .bufferedReader()
            .readLine()
}
