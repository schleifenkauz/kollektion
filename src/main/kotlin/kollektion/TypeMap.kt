/**
 *@author Nikolaus Knop
 */

package kollektion

import kotlin.reflect.KType
import kotlin.reflect.full.isSubtypeOf
import kotlin.reflect.full.isSupertypeOf
import kotlin.reflect.typeOf

/**
 * A [TransitiveReductionMap] that maps [KType]s to values of type [V]
 */
class TypeMap<V : Any> private constructor(
    factory: TransitiveMap.Factory,
    relation: (KType, KType) -> Boolean
) : TransitiveMap<KType, V> by factory.withRelation(relation) {
    /**
     * Syntactic sugar for `get(typeOf<T>())`
     */
    @OptIn(ExperimentalStdlibApi::class)
    inline fun <reified T> get() = get(typeOf<T>())

    /**
     * Syntactic sugar for `set(typeOf<T>(), value)`
     */
    @OptIn(ExperimentalStdlibApi::class)
    inline fun <reified T> set(value: V) {
        set(typeOf<T>(), value)
    }

    companion object {
        /**
         * @return A [TypeMap] where values are associated with the key type and all of its supertypes
         */
        fun <V : Any> contravariant(): TypeMap<V> =
            TypeMap(CachedTransitiveMap) { a, b -> a != b && b.isSupertypeOf(a) }

        /**
         * @return A [TypeMap] where values are associated with the key type and all of its subtypes
         */
        fun <V : Any> covariant(): TypeMap<V> = TypeMap(CachedTransitiveMap) { a, b -> a != b && b.isSubtypeOf(a) }
    }
}