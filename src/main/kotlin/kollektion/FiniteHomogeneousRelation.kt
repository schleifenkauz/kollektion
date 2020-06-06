/**
 *@author Nikolaus Knop
 */

package kollektion

internal class FiniteHomogeneousRelation<T> private constructor(
    private val relation: (T, T) -> Boolean,
    private val domain: MutableSet<T> = mutableSetOf(),
    private val related: MutableMap<T, MutableSet<T>> = mutableMapOf(),
    private val reversed: MutableMap<T, MutableSet<T>> = mutableMapOf(),
    private val pairs: MutableSet<Pair<T, T>> = mutableSetOf(),
    private val reversedPairs: MutableSet<Pair<T, T>> = mutableSetOf(),
    private val isReversed: Boolean = false
) {

    fun insert(a: T): Boolean {
        if (!domain.add(a)) return false
        related[a] = mutableSetOf()
        reversed[a] = mutableSetOf()
        for (b in domain) {
            if (relation(a, b)) relate(a, b)
            if (relation(b, a)) relate(b, a)
        }
        return true
    }

    private fun relate(a: T, b: T) {
        pairs.add(a to b)
        reversedPairs.add(b to a)
        related[a]!!.add(b)
        reversed[b]!!.add(a)
    }

    fun pairs(): Sequence<Pair<T, T>> =
        if (isReversed) pairs.asSequence().map { (a, b) -> b to a }
        else pairs.asSequence()

    fun relatedElements(element: T): Set<T> =
        related[element] ?: error("Element $element is not in the domain of this relation")

    fun reversed() = FiniteHomogeneousRelation(
        relation = { d, i -> relation(i, d) },
        domain = domain,
        related = reversed,
        reversed = related,
        pairs = reversedPairs,
        reversedPairs = pairs,
        isReversed = !isReversed
    )

    fun domain(): Set<T> = domain

    companion object {
        fun <Domain> withRelation(relation: (Domain, Domain) -> Boolean) = FiniteHomogeneousRelation(relation)
    }
}