package kollektion.graph

/**
 * An implementation of a [Graph] which is stored as an adjacency list.
 */
class AdjacencyListGraph<T, V : Vertex<T>>(override val vertices: List<V>, private val adj: List<Collection<V>>) :
    Graph<T, V> {
    override val size: Int
        get() = vertices.size

    override fun edgesFrom(vertex: V): Iterable<V> = adj[vertex.index]
}