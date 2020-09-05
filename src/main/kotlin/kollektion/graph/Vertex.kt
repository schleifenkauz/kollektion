package kollektion.graph

/**
 * Represents a vertex with value of type [T] attached.
 */
interface Vertex<out T> {
    /**
     * The zero-based index of this vertex.
     */
    val index: Int

    /**
     * The value attached to this vertex.
     */
    val value: T
}