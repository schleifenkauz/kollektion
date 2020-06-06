/**
 *@author Nikolaus Knop
 */

package kollektion

/**
 * A counter is a mutable set that also stores how many times an element was added.
*/
class Counter<T>(private val set: MutableSet<T> = mutableSetOf()) {
    private val counts = mutableMapOf<T, Int>()

    /**
     * Add the given element to this collection
     *
     * If the element was already present its counter is incremented
     * Otherwise it is added to the set and its counter is set to 1.
     * @return `true` if the element was not present before.
    */
    fun add(t: T): Boolean {
        val new = set.add(t)
        if (!new) counts[t] = counts[t]!! + 1
        else counts[t] = 1
        return new
    }

    /**
     * Remove the given element from this collection by decrementing its counter.
     *
     * If the elements counter is now zero it is removed from the set.
    */
    fun remove(t: T): Boolean {
        return if (t in counts) {
            val old = counts[t]!!
            if (old == 1) {
                counts.remove(t)
                set.remove(t)
                true
            } else {
                counts[t] = old - 1
                false
            }
        } else false
    }

    /**
     * Add all the given elements to this collection.
    */
    fun addAll(ts: Iterable<T>) {
        ts.forEach { add(it) }
    }

    /**
     * Merge the given counter into this collection.
     *
     * For elements that were not contained in this collection before their counter is set to the count in the given counter.
     * For elements that already had a non-zero count associated the count from the given counter is added.
     */
    fun addAll(counter: Counter<T>) {
        counter.counts.forEach { (k, count) ->
            val new = set.add(k)
            if (!new) counts[k] = counts[k]!! + count
            else counts[k] = count
        }
    }

    /**
     * Remove all the given elements from this collection.
    */
    fun removeAll(ts: Iterable<T>) {
        ts.forEach { remove(it) }
    }

    /**
     * Clear this collection by setting all counts to zero.
    */
    fun clear() {
        counts.clear()
        set.clear()
    }

    /**
     * Return a [Set] containing all elements with a non-zero count.
    */
    fun asSet(): Set<T> = set
}