/**
 *@author Nikolaus Knop
 */

package kollektion.graph

/**
 * Skeletal implementation of [Graph]s which store edges implicitly.
 */
abstract class ImplicitGraph<T>(values: Collection<T>) : Graph<T, SimpleVertex<T>> {
    final override val vertices: List<SimpleVertex<T>> = values.mapIndexed(::SimpleVertex)

    private val index = vertices.associate { (i, v) -> v to i }

    final override val size: Int get() = vertices.size

    /**
     * Return an iterable containing all the values which should be connected to the given [value].
     */
    protected abstract fun edgesFrom(value: T): Iterable<T>

    override fun edgesFrom(vertex: SimpleVertex<T>): Iterable<SimpleVertex<T>> =
        edgesFrom(vertex.value).mapNotNull { v -> if (v in index) SimpleVertex(index.getValue(v), v) else null }
}