/**
 * @author Nikolaus Knop
 */

package kollektion

import org.spekframework.spek2.dsl.GroupBody
import org.spekframework.spek2.dsl.TestBody
import org.spekframework.spek2.style.gherkin.*
import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.InvocationKind.EXACTLY_ONCE
import kotlin.contracts.contract

@OptIn(ExperimentalContracts::class)
inline fun GroupBody.feature(name: String, crossinline body: FeatureBody.() -> Unit) {
    contract {
        callsInPlace(body, EXACTLY_ONCE)
    }
    Feature(name) { body() }
}

@OptIn(ExperimentalContracts::class)
inline fun FeatureBody.scenario(name: String, crossinline body: ScenarioBody.() -> Unit) {
    contract {
        callsInPlace(body, EXACTLY_ONCE)
    }
    Scenario(name) { body() }
}

@OptIn(ExperimentalContracts::class)
inline fun ScenarioBody.`when`(name: String, crossinline body: TestBody.() -> Unit) {
    contract {
        callsInPlace(body, EXACTLY_ONCE)
    }
    When(name) { body() }
}

@OptIn(ExperimentalContracts::class)
inline fun ScenarioBody.then(name: String, crossinline body: TestBody.() -> Unit) {
    contract {
        callsInPlace(body, EXACTLY_ONCE)
    }
    When(name) { body() }
}