package kollektion.graph

/**
 * A simple vertex whose value is its index.
 */
data class IntegerVertex(override val index: Int) : Vertex<Int> {
    override val value: Int
        get() = index
}