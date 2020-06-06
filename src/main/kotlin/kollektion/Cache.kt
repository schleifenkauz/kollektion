/**
 *@author Nikolaus Knop
 */

package kollektion

import kollektion.Cache.State.Cached
import kollektion.Cache.State.Invalid

/**
 * A cache is used to prevent unnecessary multiple computation of an expensive function.
*/
class Cache<T>(private val compute: () -> T) {
    private var state: State<T> = Invalid

    /**
     * Invalidates the cache such that the next call of [get] has to compute the value again.
    */
    fun invalidate() {
        state = Invalid
    }

    /**
     * Compute the value or use a cached one.
    */
    fun get(): T = when (val s = state) {
        is Cached  -> s.value
        is Invalid -> compute().also { v -> state = Cached(v) }
    }

    private sealed class State<out T> {
        data class Cached<T>(val value: T) : State<T>()

        object Invalid : State<Nothing>()
    }
}