/**
 *@author Nikolaus Knop
 */

package kollektion

import org.spekframework.spek2.Spek
import org.spekframework.spek2.style.gherkin.Feature
import kotlin.test.assertEquals
import kotlin.test.assertNull

class TypeMapSpec : Spek({
    Feature("covariant class map") {
        val m = TypeMap.covariant<Int>()
        m.set<List<Number>>(1)
        Scenario("get associated value") {
            When("key is exact same type") {}
            Then("returns the associated value") {
                assertEquals(1, m.get<List<Number>>())
            }
            When("key is supertype") {}
            Then("returns the value associated with the subtype of the key") {
                assertEquals(1, m.get<Collection<Number>>())
            }
            When("key is subtype") {}
            Then("returns null") {
                assertNull(m.get<ArrayList<out Number>>())
            }
            When("key has stronger type arguments") {}
            Then("returns null") {
                assertNull(m.get<List<Int>>())
            }
            When("key has weaker type arguments") {}
            Then("returns the value associated with the subtype of the key") {
                assertEquals(1, m.get<List<Any>>())
            }
            When("there are multiple subtypes with associated values") {
                m.set<ArrayList<out Int>>(2)
            }
            Then("it chooses the nearest one") {
                assertEquals(1, m.get<Collection<Number>>())
            }
        }
    }
    Feature("contravariant class map") {
        val m = TypeMap.contravariant<Int>()
        m.set<List<Number>>(1)
        Scenario("get associated value") {
            When("key is exact same type") {}
            Then("returns the associated value") {
                assertEquals(1, m.get<List<Number>>())
            }
            When("key is supertype") {}
            Then("returns null") {
                assertNull(m.get<Collection<Number>>())
            }
            When("key is subtype") {}
            Then("returns the value associated with the supertype of the key") {
                assertEquals(1, m.get<ArrayList<Number>>())
            }
            When("key has stronger type arguments") {}
            Then("returns the value associated with the supertype of the key") {
                assertEquals(1, m.get<List<Int>>())
            }
            When("key has weaker type arguments") {}
            Then("returns null") {
                assertNull(m.get<List<Any>>())
            }
            When("there are multiple supertypes with associated values") {
                m.set<Iterable<Int>>(2)
            }
            Then("it chooses the nearest one") {
                assertEquals(1, m.get<ArrayList<Int>>())
            }
        }
    }
})