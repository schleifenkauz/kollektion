package kollektion.graph

internal operator fun <T> Array<T>.get(index: Vertex<*>) = get(index.index)
internal operator fun <T> Array<T>.set(index: Vertex<*>, value: T) {
    set(index.index, value)
}

internal operator fun IntArray.get(index: Vertex<*>) = get(index.index)
internal operator fun IntArray.set(index: Vertex<*>, value: Int) {
    set(index.index, value)
}

internal operator fun BooleanArray.get(index: Vertex<*>) = get(index.index)
internal operator fun BooleanArray.set(index: Vertex<*>, value: Boolean) {
    set(index.index, value)
}

internal fun <T> List<T>.asVertices(): List<SimpleVertex<T>> = mapIndexed { index, t -> SimpleVertex(index, t) }