/**
 *@author Nikolaus Knop
 */

package kollektion

/**
 * A trie data structure. Words are attached with objects of type [L].
 * @property ignoreCase if `true` the case of the letters in the words are ignored
 */
class Trie<L : Any>(var ignoreCase: Boolean = false) {
    private val root = MutableNode<L>()

    /**
     * Insert the given string into the trie and attach the given [value] to it.
     */
    fun insert(word: String, value: L) {
        var n = root
        for (c in word) {
            n = n.children.getOrPut(c) { MutableNode() }
        }
        n.values.add(value)
    }

    /**
     * Get the node represented by the given prefix or `null` if there is no string with the given prefix.
     */
    fun getNode(prefix: String): Node<L>? = getMutableNode(prefix)

    private fun getMutableNode(prefix: String): MutableNode<L>? {
        var n = root
        for (c in prefix) {
            var nxt = n.children[c]
            if (nxt == null && ignoreCase && c.isLetter()) {
                nxt = if (c.isUpperCase()) n.children[c.lowercaseChar()] else n.children[c.uppercaseChar()]
            }
            n = nxt ?: return null
        }
        return n
    }

    /**
     * Represents a node in the trie.
     */
    interface Node<out L : Any> {
        /**
         * The children of this node.
         */
        val children: Map<Char, Node<L>>

        /**
         * The value of this node. Only exists if some word in the trie ends in this node.
         */
        val values: Collection<L>
    }

    private class MutableNode<L : Any> : Node<L> {
        override val values: MutableSet<L> = mutableSetOf()
        override val children: MutableMap<Char, MutableNode<L>> = mutableMapOf()
    }
}