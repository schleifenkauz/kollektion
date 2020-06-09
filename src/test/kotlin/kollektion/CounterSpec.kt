/**
 *@author Nikolaus Knop
 */

package kollektion

import org.spekframework.spek2.Spek
import org.spekframework.spek2.style.gherkin.Feature
import kotlin.test.*

class CounterSpec : Spek({
    Feature("Counter") {
        val c = Counter<Int>()
        var modified: Boolean
        Scenario("add element") {
            `when`("then given element wasn't contained before") {
                modified = c.add(1)
            }
            then("it should return true") {
                assertTrue(modified)
            }
            then("it should add the element to the set") {
                assertEquals(setOf(1), c.asSet())
            }
            `when`("adding the same element again") {
                modified = c.add(1)
            }
            then("it should return false") {
                assertFalse(modified)
            }
        }
        Scenario("remove element") {
            `when`("removing an element that wasn't in the collection") {
                modified = c.remove(2)
            }
            then("it should return false") {
                assertFalse(modified)
            }
            then("it should not modify the set") {
                assertEquals(setOf(1), c.asSet())
            }
            `when`("removing an element whose count was greater than one") {
                modified = c.remove(1)
            }
            then("it should return false") {
                assertFalse(modified)
            }
            then("it should not modify the set") {
                assertEquals(setOf(1), c.asSet())
            }
            `when`("removing an element whose count is one") {
                modified = c.remove(1)
            }
            then("it should return true") {
                assertTrue(modified)
            }
            then("it should remove the element from the set") {
                assertEquals(emptySet(), c.asSet())
            }
        }
        Scenario("add multiple elements") {
            `when`("adding multiple elements that weren't contained") {
                modified = c.addAll(listOf(1, 2, 3))
            }
            then("it should return true") {
                assertTrue(modified)
            }
            then("it should add all the elements to the set") {
                assertEquals(setOf(1, 2, 3), c.asSet())
            }
            `when`("adding elements that were already contained") {
                modified = c.addAll(setOf(1, 3))
            }
            then("it should return false") {
                assertFalse(modified)
            }
            then("it should not modify the set") {
                assertEquals(setOf(1, 2, 3), c.asSet())
            }
        }
        Scenario("remove multiple elements") {
            `when`("removing elements that were not in the collection") {
                modified = c.removeAll(setOf(4, 5, 6))
            }
            then("it should return false") {
                assertFalse(modified)
            }
            then("it should not modify the set") {
                assertEquals(setOf(1, 2, 3), c.asSet())
            }
            `when`("removing an elements whose count was greater than one") {
                modified = c.removeAll(setOf(1, 3))
            }
            then("it should return false") {
                assertFalse(modified)
            }
            then("it should not modify the set") {
                assertEquals(setOf(1, 2, 3), c.asSet())
            }
            `when`("removing an element whose count is one") {
                modified = c.removeAll(setOf(1, 2))
            }
            then("it should return true") {
                assertTrue(modified)
            }
            then("it should remove the element from the set") {
                assertEquals(setOf(3), c.asSet())
            }
        }
        Scenario("clear") {
            `when`("clearing") {
                c.clear()
            }
            then("it should remove all elements") {
                assertEquals(emptySet(), c.asSet())
            }
        }
    }
})