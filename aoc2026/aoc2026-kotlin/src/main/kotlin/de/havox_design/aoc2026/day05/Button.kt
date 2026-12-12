package de.havox_design.aoc2026.day05

data class Button(val operator: Operator, val a: Int? = null, val b: Int? = null) {
    companion object {
        val buttonRegex = Regex("""\[(?:(oct)|(bksp)|([*/])?(\d+)|(\d+)->(\d+))]""")

        fun parseButton(text: String): Button {
            val match = requireNotNull(buttonRegex.matchEntire(text)) {
                "Invalid button: $text"
            }
            val [oct, bksp, prefix, operand, from, to] = match
                .destructured

            return when {
                oct.isNotEmpty() -> Button(Operator.OCT)
                bksp.isNotEmpty() -> Button(Operator.BKSP)
                from.isNotEmpty() -> Button(Operator.REPLACE, from.toInt(), to.toInt())
                prefix == "*" -> Button(Operator.MULTIPLY, operand.toInt())
                prefix == "/" -> Button(Operator.DIVIDE, operand.toInt())
                else -> Button(Operator.APPEND, operand.toInt())
            }
        }

        fun parseButtons(line: String): List<Button> = line
            .trim()
            .split(Regex("""\s+"""))
            .map(::parseButton) + Button(Operator.NOP)

        fun executeButton(button: Button, value: Long): Long {
            return when (button.operator) {
                Operator.APPEND -> value * 10 + button.a!!
                Operator.MULTIPLY -> value * button.a!!
                Operator.DIVIDE -> value / button.a!!
                Operator.REPLACE -> value
                    .toString()
                    .replace(button.a!!.toString(), button.b!!.toString())
                    .toLong()

                Operator.OCT -> value
                    .toString(8)
                    .toLong()

                Operator.BKSP -> value / 10
                Operator.NOP -> value
            }
        }
    }
}
