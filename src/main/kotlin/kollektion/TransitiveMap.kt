/**
 * @author Nikolaus Knop
 */

package kollektion

/**
 * A *transitive map* is a map that associates its keys not only with the directly put values but also with
 * the values associated with keys that are linked via a specified [relation].
 * That is: get(k) = v and relation(k', k) => get(k') = v.
 */
interface TransitiveMap<K : Any, V : Any> {
    /**
     * The relation that is used to get associated values.
     *
     * It has to be:
     * 1. anti-symmetric: relation(a, b) => !relation(b, a) for all a, b: K.
     * 2. anti-reflexive: !relation(a, a) for all a: K.
     * 3. transitive: relation(a, b) and relation (b, c) => relation(a, c) for all a, b, c: K
     *
     * This means that the graph G = (V, E) where E = relation, V: set of K
     * induced by the relation
     * 1. has no anti-parallel edges: (a, b) in E => (b, a) !in E for all a, b in V
     * 2. has no self-edges: (a, a) !in E for all a in V
     * 3. is equal to its transitive closure: (a, b) in E and (b, c) in E => (a, c) in E for all a, b, c in V
     */
    val relation: (queried: K, stored: K) -> Boolean

    /**
     * Put the entry ([key], [value]) into the map.
     *
     * If there was already a value associated with [key] this value is overridden.
    */
    operator fun set(key: K, value: V)

    /**
     * Return the value associated with a *nearest* key from the given [key].
     *
     * A key k' is called nearest to k only if the following conditions hold:
     * * There is an entry (k', v) in the map
     * * k' is linked to k by the relation: relation(k, k')
     * * There is no key with an associated value that lies "between" k and k':
     * there exists no key k'' such that relation(k, k'') and relation(k'', k').
     *
     * If multiple keys are *nearest* a candidate is chosen randomly.
     * If no key is nearest than ``null`` is returned.
     */
    operator fun get(key: K): V?

    /**
     * Factory for implementations of the [TransitiveMap] interface.
    */
    interface Factory {
        /**
         * Create a new [TransitiveMap] with the given [relation]
        */
        fun <K : Any, V : Any> withRelation(relation: (K, K) -> Boolean): TransitiveMap<K, V>
    }
}