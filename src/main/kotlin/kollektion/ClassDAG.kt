/**
 *@author Nikolaus Knop
 */

package kollektion

import kotlin.reflect.KClass
import kotlin.reflect.full.isSubclassOf

/**
 * A Class DAG is represents a directed acyclic graph of [KClass]s whose edges are given by the subclass-relation.
 */
class ClassDAG {
    private val rel = FiniteHomogeneousRelation.withRelation<KClass<*>> { a, b -> b.isSubclassOf(a) }

    /**
     * Add the given class to vertex-set `V` of this graph.
     */
    fun insert(cls: KClass<*>): Boolean = rel.insert(cls)

    /**
     * Return the vertex-set `V` of all classes inside this graph.
     */
    fun vertices(): Set<KClass<*>> = rel.domain()

    /**
     * Return all subclasses of the given class that are vertices of this graph.
     */
    fun subclassesOf(cls: KClass<*>): Set<KClass<*>> = rel.relatedElements(cls)

    /**
     * Return all superclasses of the given class that are vertices of this graph.
     */
    fun superclassesOf(cls: KClass<*>): Set<KClass<*>> = rel.reversed().relatedElements(cls)
}