package kollektion.graph

import java.util.*

/**
 * Order the values attached to the vertices of this graph,
 * such that if an edge (u -> v) exists, u comes before v in the list.
 * If no such ordering exists because there is a cycle in the graph, `null` is returned.
 */
fun <T, V : Vertex<T>> Graph<T, V>.topologicalSort(): List<T>? {
    val inDegree = IntArray(size)
    for ((_, v) in edges) inDegree[v]++
    val q = vertices.filterTo(LinkedList()) { u -> inDegree[u] == 0 }
    val res = mutableListOf<T>()
    while (q.isNotEmpty()) {
        val u = q.poll()
        res.add(u.value)
        for (v in edgesFrom(u)) {
            inDegree[v]--
            if (inDegree[v] == 0) q.offer(v)
        }
    }
    return res.takeIf { it.size == this.size }
}