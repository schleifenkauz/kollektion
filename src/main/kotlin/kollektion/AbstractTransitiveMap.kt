/**
 * @author Nikolaus Knop
 */

package kollektion

/**
 * Skeletal implementation of [TransitiveMap].
*/
abstract class AbstractTransitiveMap<K : Any, V : Any>(
    override val relation: (K, K) -> Boolean,
    /**
     * The underlying map that is used to store entries.
     */
    protected val wrapped: MutableMap<K, V> = mutableMapOf()
) : TransitiveMap<K, V>
