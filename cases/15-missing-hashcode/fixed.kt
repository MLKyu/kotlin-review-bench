/** A cell on the board. Two cells with the same row and column are the same cell. */
class Cell(val row: Int, val column: Int) {
    override fun equals(other: Any?) = other is Cell && other.row == row && other.column == column
    override fun hashCode() = 31 * row + column
    override fun toString() = "($row, $column)"
}

class Board {
    private val marked = HashSet<Cell>()
    fun mark(cell: Cell) { marked.add(cell) }
    fun isMarked(cell: Cell) = cell in marked
}
