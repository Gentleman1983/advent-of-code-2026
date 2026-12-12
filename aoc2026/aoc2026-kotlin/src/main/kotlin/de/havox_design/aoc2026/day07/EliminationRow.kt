package de.havox_design.aoc2026.day07

data class EliminationRow(
    val coefficients: LongArray,
    var x: Long,
    var y: Long
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        if (javaClass != other?.javaClass) {
            return false
        }

        other as EliminationRow

        if (x != other.x) {
            return false
        }

        if (y != other.y) {
            return false
        }

        if (!coefficients.contentEquals(other.coefficients)) {
            return false
        }

        return true
    }

    override fun hashCode(): Int {
        var result = x.hashCode()
        result = 31 * result + y.hashCode()
        result = 31 * result + coefficients.contentHashCode()
        return result
    }
}

fun EliminationRow.multiplyPivot(pivot: EliminationRow, column: Int) {
    require(coefficients.size == pivot.coefficients.size)

    val p = pivot
        .coefficients[column]
    val f = coefficients[column]

    if (f != 0L) {
        coefficients
            .forEachIndexed { index, lng ->
                coefficients[index] = p * lng - f * pivot.coefficients[index]
            }
        this.x = p * this.x - f * pivot.x
        this.y = p * this.y - f * pivot.y
    }
}