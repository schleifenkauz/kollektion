package kollektion.graph

/**
 * A simple vertex composed of an [index] and an attached [value].
 */
data class SimpleVertex<T>(override val index: Int, override val value: T) : Vertex<T>