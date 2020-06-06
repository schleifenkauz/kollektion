/**
 *@author Nikolaus Knop
 */

package kollektion

import kotlin.reflect.KType
import kotlin.reflect.full.isSubtypeOf

/**
 * A Type DAG is represents a directed acyclic graph of [KType]s whose edges are given by the subtype-relation.
*/
class TypeDAG {
    private val rel = FiniteHomogeneousRelation.withRelation<KType> { a, b -> a != b && b.isSubtypeOf(a) }

    /**
     * Add the given [type] to vertex-set `V` of this graph.
    */
    fun insert(type: KType) {
        rel.insert(type)
    }

    /**
     * Return the vertex-set `V` of all types inside this graph.
    */
    fun vertices(): Set<KType> = rel.domain()

    /**
     * Return all subtypes of the given [type] that are vertices of this graph.
    */
    fun subtypesOf(type: KType): Set<KType> = rel.relatedElements(type)

    /**
     * Return all supertypes of the given [type] that are vertices of this graph.
    */
    fun supertypesOf(type: KType): Set<KType> = rel.reversed().relatedElements(type)
}