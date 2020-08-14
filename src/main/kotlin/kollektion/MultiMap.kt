/**
 *@author Nikolaus Knop
 */

package kollektion

/**
 * A MultiMap just behaves like a map from keys to sets of values
 * but has some helper functions to avoid unnecessary boilerplate.
 */
class MultiMap<K, V>(private val wrapped: MutableMap<K, MutableSet<V>> = mutableMapOf()) :
    MutableMap<K, MutableSet<V>> by wrapped {
    /**
     * Returns the values associated with the given [key] or an empty map if there were no items associated with the key.
     */
    override fun get(key: K): MutableSet<V> = wrapped.getOrPut(key) { mutableSetOf() }

    /**
     * Associate the given [value] with the specified [key].
     */
    fun put(key: K, value: V) {
        get(key).add(value)
    }
}