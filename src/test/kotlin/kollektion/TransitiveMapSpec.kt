/**
 *@author Nikolaus Knop
 */

package kollektion

import org.spekframework.spek2.Spek
import org.spekframework.spek2.style.specification.describe
import kotlin.test.assertEquals
import kotlin.test.assertNull

abstract class TransitiveMapSpec(factory: TransitiveMap.Factory) : Spek({
    defaultTimeout = 1000000000
    describe("transitive map") {
        val map = factory.withRelation<Int, Int> { a, b -> a > b }
        context("only one key value pair") {
            it("should find the value associated with the exact key") {
                map[0] = 0
                assertEquals(0, map[0])
            }
            it("should find a value associated with a greater key") {
                assertEquals(0, map[1])
            }
            it("should not find a value associated with a smaller key") {
                assertNull(map[-1])
            }
        }
        context("a bigger key value pair") {
            it("should find a the value nearest to the given key") {
                map[3] = 3
                assertEquals(3, map[4])
            }
            it("should not find a value bigger than the key") {
                assertEquals(0, map[2])
            }
        }
        context("replace value") {
            it("should return the new value when queried") {
                map[0] = 1
                assertEquals(1, map[0])
            }
            it("should return the new value when querying a bigger key already used") {
                assertEquals(1, map[2])
            }
        }
    }
})
class CachedTransitiveMapSpec : TransitiveMapSpec(CachedTransitiveMap)

class TransitiveReductionMapSpec : TransitiveMapSpec(TransitiveReductionMap)

