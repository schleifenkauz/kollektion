/**
 *@author Nikolaus Knop
 */

package kollektion

import org.spekframework.spek2.Spek
import org.spekframework.spek2.style.gherkin.Feature
import kotlin.test.*

class TrieSpec : Spek({
    Feature("trie") {
        val t = Trie<Int>()
        t.insert("abc", 1)
        t.insert("abd", 2)
        var node: Trie.Node<Int>? = null
        Scenario("insert words and check if prefixes exist") {
            When("querying for an existent prefix") {
                node = t.getNode("ab")
            }
            Then("it should return the appropriate node") {
                assertNotNull(node)
            }
            When("querying for a non existent prefix") {
                node = t.getNode("z")
            }
            Then("it should return null") {
                assertNull(node)
            }
        }
        lateinit var values: Collection<Int>
        Scenario("query values") {
            When("getting the values of a node that does not represent a full string") {
                values = t.getNode("ab")!!.values
            }
            Then("it should return an empty list") {
                assert(values.isEmpty())
            }
            When("getting the values of a node that represents a full string") {
                values = t.getNode("abc")!!.values
            }
            Then("it should return a list of that single value") {
                assertEquals(setOf(1), values)
            }
            When("getting the values of a node with multiple values") {
                t.insert("abc", 3)
                values = t.getNode("abc")!!.values
            }
            Then("it should return a list of all these values") {
                assertEquals(setOf(1, 3), values)
            }
        }
    }
})