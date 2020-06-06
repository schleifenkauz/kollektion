/**
 *@author Nikolaus Knop
 */

package kollektion

import java.lang.ref.WeakReference
import java.util.*

/**
 * A [HashMap] with weak keys and weak values.
*/
class DoubleWeakHashMap<K, V> : WeakValuesMap<K, V>(WeakHashMap<K, WeakReference<V>>())