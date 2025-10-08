													Trie Data Structure

A trie (prefix tree) is a tree-like data structure optimized for storing and querying strings by their prefixes, enabling operations like insert, search, prefix lookup, and delete in time proportional to the string length 
O(L) O(L), not the number of stored words.

                                                    What it is

A trie organizes words character by character from a common root; each edge represents a character and each node represents a prefix accumulated along the path.

Nodes usually store child pointers (array or map) and a flag marking whether a complete word ends at that node.

Because prefixes are shared, words like “car”, “care”, and “career” reuse the c→a→r path before branching.

                                                Why use it

Fast prefix operations: Checking existence of a word or listing words with a prefix runs in 
O(L) O(L), ideal for autocomplete and predictive typing.

No hash collisions and natural lexicographic traversal: It’s easy to enumerate all words under a prefix in sorted order, unlike plain hashing.

Predictable latency: Each query cost scales with input length, not dataset size, useful for interactive systems.

                                        
                                        Core operations (conceptual)

Insert: Walk characters from root; create missing child nodes; mark end-of-word at the last node.

Search: Walk characters; succeed only if the final node exists and is marked as an end-of-word.

StartsWith: Walk characters; succeed if the path exists, regardless of end-of-word.

Delete: Unset end-of-word at the terminal node; prune nodes upward only if a node has no children and is not an end for another word.

                                            
                                            Example

Insert “car”, “care”, “career”: The path c→a→r is shared; “care” continues to ‘e’, and “career” continues ‘e’→‘e’→‘r’.

Delete “car”: Remove only the end-of-word mark at ‘r’, keeping nodes for “care” and “career”; structure remains intact.

Space–time trade-offs
Arrays (size 26 for lowercase a–z): Faster constant-time child access, more memory for sparse data.

Hash maps/dicts: Less memory for sparse alphabets, slightly higher constant factors.

Variants: Compressed tries (radix trees) merge single-child chains to reduce memory; bitwise tries operate on bits for integers/IPs.

                                    
                                    Real-world uses

Autocomplete and spell-check: Rapid prefix queries and suggestion generation.

Routing/longest prefix match: Bitwise tries on IP prefixes for fast lookups.

Dictionary/index services: Efficient prefix search and ordered enumeration of keys.	


                                Refer the link of the visual representation of trie DS

https://www.cs.usfca.edu/~galles/visualization/Trie.html
