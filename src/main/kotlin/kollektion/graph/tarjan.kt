package kollektion.graph

import java.util.*
import kotlin.math.min

private class Tarjan<T, V : Vertex<T>>(graph: Graph<T, V>) : DFS<T, V>(graph) {
    val stack = Stack<V>()
    val inStack = BooleanArray(graph.size)
    val components = mutableListOf<MutableList<V>>()
    val component = IntArray(graph.size)
}

private fun <T, V : Vertex<T>> Tarjan<T, V>.tarjanDFS(u: V) {
    num[u] = idx
    low[u] = num[u]
    idx++
    stack.push(u)
    inStack[u] = true
    for (v in graph.edgesFrom(u)) {
        if (num[v] == -1) {
            tarjanDFS(v)
            low[u] = min(low[u], low[v])
        } else if (inStack[v]) {
            low[u] = min(low[u], num[v])
        }
    }
    if (low[u] == num[u]) {
        val c = mutableListOf<V>()
        do {
            val v = stack.pop()
            inStack[v] = false
            c.add(v)
            component[v] = components.size
        } while (v != u)
        components.add(c)
    }
}

private fun <T, V : Vertex<T>> Tarjan<T, V>.connectedComponents() {
    for (u in graph.vertices) {
        if (num[u] == -1) tarjanDFS(u)
    }
}

/**
 * Computes the *strongly connected components* of this [Graph].
 */
fun <T, V : Vertex<T>> Graph<T, V>.connectedComponents(): List<List<V>> = with(Tarjan(this)) {
    connectedComponents()
    components
}

/**
 * A condensed graph is a graph whose vertices are the strongly connected components of the original graph
 * and whose edges are the edges of the original graph which connected two distinct SCCs.
 */
typealias CondensedGraph<V> = Graph<Collection<V>, Vertex<Collection<V>>>

/**
 * Condense this graph.
 * @see CondensedGraph
 */
fun <T, V : Vertex<T>> Graph<T, V>.condense(): CondensedGraph<V> = with(Tarjan(this)) {
    connectedComponents()
    val adj = List(components.size) { mutableSetOf<Int>() }
    for (u in vertices) {
        for (v in edgesFrom(u)) {
            val c = component[u]
            val d = component[v]
            if (c != d) adj[c].add(d)
        }
    }
    AdjacencyListGraph(components.asVertices(), adj.map { it.map { i -> SimpleVertex(i, components[i]) } })
}
