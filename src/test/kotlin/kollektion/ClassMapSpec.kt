/**
 *@author Nikolaus Knop
 */

package kollektion

import org.spekframework.spek2.Spek
import org.spekframework.spek2.style.gherkin.Feature
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ClassMapSpec : Spek({
    Feature("covariant class map") {
        val m = ClassMap.covariant<Int>()
        m.set<Type>(1)
        m.set<Any>(0)
        Scenario("get associated value") {
            When("key is exact same type") {}
            Then("returns the associated value") {
                assertEquals(1, m.get<Type>())
            }
            When("key is supertype") {}
            Then("returns the value associated with the subtype") {
                assertEquals(1, m.get<Super>())
            }
            When("key is subtype") {}
            Then("returns null") {
                assertNull(m.get<Sub>())
            }
        }
    }
    Feature("contravariant class map") {
        val m = ClassMap.contravariant<Int>()
        m.set<Type>(1)
        Scenario("get associated value") {
            When("key is exact same type") {}
            Then("returns the associated value") {
                assertEquals(1, m.get<Type>())
            }
            When("key is supertype") {}
            Then("returns null") {
                assertNull(m.get<Super>())
            }
            When("key is subtype") {}
            Then("returns the value associated with the supertype") {
                assertEquals(1, m.get<Sub>())
            }
        }
    }
}) {
    interface Super
    interface Type : Super
    interface Sub : Type
}