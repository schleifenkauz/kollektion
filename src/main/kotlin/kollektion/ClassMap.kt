/**
 *@author Nikolaus Knop
 */

package kollektion

import kollektion.TransitiveMap.Factory
import kotlin.reflect.KClass
import kotlin.reflect.full.isSubclassOf
import kotlin.reflect.full.isSuperclassOf

/**
 * A [TransitiveReductionMap] that maps [KClass]es to values
 */
class ClassMap<V : Any> private constructor(
    factory: Factory,
    relation: (KClass<*>, KClass<*>) -> Boolean
) : TransitiveMap<KClass<*>, V> by factory.withRelation(relation) {
    /**
     * Syntactic sugar for `get(T::class)`
     */
    @OptIn(ExperimentalStdlibApi::class)
    inline fun <reified T> get(): V? = get(T::class)

    /**
     * Syntactic sugar for [TransitiveReductionMap.set]`(T::class, value)`
     */
    @OptIn(ExperimentalStdlibApi::class)
    inline fun <reified T> set(value: V) {
        set(T::class, value)
    }

    companion object {
        /**
         * @return A [ClassMap] where values are associated with the key class and all of its superclasses
         */
        fun <V : Any> contravariant(): ClassMap<V> = ClassMap(CachedTransitiveMap) { a, b -> a != b && b.isSuperclassOf(a) }

        /**
         * @return A [ClassMap] where values are associated with the key class and all of its subclasses
         */
        fun <V : Any> covariant(): ClassMap<V> = ClassMap(CachedTransitiveMap) { a, b -> a != b && b.isSubclassOf(a) }
    }
}