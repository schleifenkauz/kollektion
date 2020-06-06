/**
 *@author Nikolaus Knop
 */

package kollektion

import java.util.*

/**
 * An implementation of [TransitiveMap] that maintains the *transitive reduction* of the given [relation]
 * and uses a breadth-first-search to compute associated values.
 */
class TransitiveReductionMap<K : Any, V : Any> private constructor(relation: (queried: K, stored: K) -> Boolean) :
    AbstractTransitiveMap<K, V>(relation) {
    private val adj = mutableMapOf<K, MutableSet<K>>()
    private val rel = FiniteHomogeneousRelation.withRelation(relation)

    private fun insert(new: K) {
        if (!rel.insert(new)) return
        adj[new] = mutableSetOf()
        for ((u, v) in rel.pairs()) {
            val onTheWay = rel.reversed().relatedElements(v) intersect rel.relatedElements(u)
            if (onTheWay.isEmpty()) {
                adj[u]!!.add(v)
            }
        }
        for (u in rel.reversed().relatedElements(new)) {
            adj[u]!!.removeIf { v ->
                v in rel.relatedElements(new)
            }
        }
    }

    override fun get(key: K): V? {
        insert(key)
        val q: Queue<K> = LinkedList()
        q.offer(key)
        val visited = mutableSetOf(key)
        while (q.isNotEmpty()) {
            val u = q.poll()
            val f = wrapped[u]
            if (f != null) return f
            for (v in adj[u]!!) {
                if (visited.add(v)) {
                    q.offer(v)
                }
            }
        }
        return null
    }

    override operator fun set(key: K, value: V) {
        insert(key)
        wrapped[key] = value
    }

    companion object : TransitiveMap.Factory {
        override fun <K : Any, V : Any> withRelation(relation: (K, K) -> Boolean): TransitiveMap<K, V> =
            TransitiveReductionMap(relation)
    }
}