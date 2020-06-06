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
        val int = typeOf<Int>()
        val number = typeOf<Number>()
        val any = typeOf<Any>()
        it("should initially be empty") {
            assertEquals(emptySet(), g.vertices())
        }
        it("should include the type itself in the subtypes") {
            g.insert(number)
            assertEquals(setOf(number), g.subtypesOf(number))
        }
        it("should include the type itself in the subtypes") {
            assertEquals(setOf(number), g.supertypesOf(number))
        }
        it("should be able to list the subtypes of a type") {
            g.insert(any)
            g.insert(int)
            assertEquals(setOf(number, int), g.subtypesOf(number))
        }
        it("should be able to list the supertypes of a type") {
            assertEquals(setOf(number, any), g.supertypesOf(number))
        }
        it("should list all subtypes of kotlin.Any") {
            assertEquals(setOf(any, number, int), g.subtypesOf(any))
        }
        it("should be able to list all types in the graph") {
            assertEquals(setOf(any, number, int), g.vertices())
        }
    }
}) 