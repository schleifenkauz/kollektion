package kollektion.graph

import java.util.*

internal open class DFS<T, V : Vertex<T>>(val graph: Graph<T, V>) {
    var idx = 0
    val num = IntArray(graph.size) { -1 }
    val low = IntArray(graph.size)
}

/**
 * Determines whether the given [source] vertices are contained in a cycle of this [Graph].
 */
fun <T, V : Vertex<T>> Graph<T, V>.hasCycle(source: Collection<V>): Boolean {
    val q: Queue<V> = LinkedList(source)
    val visited = BooleanArray(size)
    for (u in source) visited[u] = true
    while (q.isNotEmpty()) {
        val u = q.poll()
        for (v in edgesFrom(u)) {
            if (visited[v]) return true
            visited[v] = true
            q.offer(v)
        }
    }
    return false
}