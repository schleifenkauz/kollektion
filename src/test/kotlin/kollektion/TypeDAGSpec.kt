/**
 *@author Nikolaus Knop
 */

package kollektion

import org.spekframework.spek2.Spek
import org.spekframework.spek2.style.specification.describe
import kotlin.reflect.typeOf
import kotlin.test.assertEquals

@OptIn(ExperimentalStdlibApi::class) class TypeDAGSpec : Spek({
    describe("a type dag") {
        val g = TypeDAG()
        it("should initially be empty") {
            assertEquals(emptySet(), g.vertices())
        }
        it("should not include the type itself in the subtypes") {
            g.insert(typeOf<Number>())
            assertEquals(emptySet(), g.subtypesOf(typeOf<Number>()))
        }
        it("should not include the type itself in the subtypes") {
            assertEquals(emptySet(), g.supertypesOf(typeOf<Number>()))
        }
        it("should be able to list the subtypes of a type") {
            g.insert(typeOf<Any>())
            g.insert(typeOf<Int>())
            assertEquals(setOf(typeOf<Int>()), g.subtypesOf(typeOf<Number>()))
        }
        it("should be able to list the supertypes of a type") {
            assertEquals(setOf(typeOf<Any>()), g.supertypesOf(typeOf<Number>()))
        }
        it("should list all subtypes of kotlin.Any") {
            assertEquals(setOf(typeOf<Number>(), typeOf<Int>()), g.subtypesOf(typeOf<Any>()))
        }
        it("should be able to list all types in the graph") {
            assertEquals(setOf(typeOf<Any>(), typeOf<Number>(), typeOf<Int>()), g.vertices())
        }
    }
}) 