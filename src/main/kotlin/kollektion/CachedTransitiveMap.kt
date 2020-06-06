/**
 *@author Nikolaus Knop
 */

package kollektion

/**
 * An implementation of [TransitiveMap] that caches the values associated with their keys to reduce computational overhead.
 */
class CachedTransitiveMap<K : Any, V : Any> private constructor(relation: (queried: K, stored: K) -> Boolean) :
    AbstractTransitiveMap<K, V>(relation) {
    private val cached = mutableMapOf<K, Pair<K, V>?>()
    private val rel = FiniteHomogeneousRelation.withRelation(relation)

    override fun get(key: K): V? {
        rel.insert(key)
        if (key in wrapped) return wrapped.getValue(key)
        if (key in cached) return cached.getValue(key)?.second
        var candidate: K? = null
        for (k in rel.relatedElements(key)) {
            if (k !in wrapped) continue
            if (candidate == null || relation(k, candidate)) {
                candidate = k
            }
        }
        return if (candidate == null) {
            cached[key] = null
            null
        } else {
            val v = wrapped.getValue(candidate)
            cached[key] = candidate to v
            v
        }
    }

    override fun set(key: K, value: V) {
        rel.insert(key)
        wrapped[key] = value
        val entry = key to value
        cached[key] = entry
        for (queried in rel.reversed().relatedElements(key)) {
            val v = cached[queried]
            if (v == null) {
                cached[queried] = entry
            } else if (key == v.first || relation(key, v.first)) {
                cached[queried] = entry
            }
        }
    }

    companion object : TransitiveMap.Factory {
        override fun <K : Any, V : Any> withRelation(relation: (K, K) -> Boolean): TransitiveMap<K, V> =
            CachedTransitiveMap(relation)
    }
}