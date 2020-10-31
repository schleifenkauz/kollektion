/**
 * @author Nikolaus Knop
 */

package kollektion.graph

/**
 * A simple graph with vertices being labeled by values of type [T]
 */
typealias SimpleGraph<T> = Graph<T, SimpleVertex<T>>

/**
 * A graph with vertices being labeled by integers
 */
typealias IndexGraph = Graph<Int, IntegerVertex>

/**
 * Create an [IndexGraph] with the edges given by the [edgeList].
 */
@JvmName("createIndexGraphFromEdgeList")
fun createIndexGraph(edgeList: List<Pair<Int, Int>>): IndexGraph {
    assert(edgeList.none { (u, v) -> u < 0 || v < 0 })
    val size = edgeList.maxOfOrNull { (u, v) -> maxOf(u, v) } ?: 0
    val adjacencyList = MutableList(size) { mutableListOf<Int>() }
    for ((a, b) in edgeList) adjacencyList[a].add(b)
    return createIndexGraph(adjacencyList)
}

/**
 * Create an [IndexGraph] with the edges given by the [adjacencyList].
 */
fun createIndexGraph(adjacencyList: List<Collection<Int>>): IndexGraph {
    val vertices = adjacencyList.indices.map { IntegerVertex(it) }
    return AdjacencyListGraph(vertices, adjacencyList.map { it.map { idx -> vertices[idx] } })
}

/**
 * Create a [SimpleGraph] with the vertices labeled by the specified [values] and the edges given by the adjacency list.
 */
fun <T> createSimpleGraph(values: List<T>, adjacencyList: List<Collection<Int>>): SimpleGraph<T> {
    val vertices = values.mapIndexed(::SimpleVertex)
    return AdjacencyListGraph(vertices, adjacencyList.map { it.map { idx -> vertices[idx] } })
}

/**
 * Create a [SimpleGraph] with the edges given by the [edgeList].
 */
fun <T> createSimpleGraph(edgeList: List<Pair<T, T>>): SimpleGraph<T> {
    val values = edgeList.flatMapTo(mutableSetOf()) { (a, b) -> setOf(a, b) }.toList()
    val indices = values.withIndex().associate { (idx, v) -> v to idx }
    val adjacencyList = MutableList(values.size) { mutableListOf<Int>() }
    for ((a, b) in edgeList) adjacencyList[indices.getValue(a)].add(indices.getValue(b))
    return createSimpleGraph(values, adjacencyList)
}
