/**
 * @author Nikolaus Knop
 */

package kollektion

import java.util.*
import kotlin.reflect.KClass
import kotlin.reflect.full.superclasses

internal fun dfsSuperclasses(cls: KClass<*>) = sequence {
    val q: Queue<KClass<*>> = LinkedList()
    val found = mutableSetOf(cls)
    q.offer(cls)
    while (q.isNotEmpty()) {
        val v = q.remove()
        yield(v)
        for (superclass in v.superclasses) {
            if (found.add(superclass)) q.offer(superclass)
        }
    }
}