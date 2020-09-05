/**
 * @author Nikolaus Knop
 */

package kollektion.graph

/**
 * Represents a graph with vertices of type [V] attached with values of type [T].
 */
interface Graph<T, V : Vertex<T>> {
    /**
     * Return an iterable containing all the vertices belonging to this graph.
     */
    val vertices: Iterable<V>

    /**
     * Return the size of this graph, that is, the number of vertices.
     */
    val size: Int

    /**
     * Return an iterable containing all neighbours of the given [vertex].
     */
    fun edgesFrom(vertex: V): Iterable<V>

    /**
     * Return a sequence of all edges in this graph.
     */
    val edges: Sequence<Pair<V, V>>
        get() = vertices.asSequence().flatMap { u -> edgesFrom(u).map { v -> u to v } }
}

