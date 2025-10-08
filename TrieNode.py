class TrieNode:
    def __init__(self):
        self.children=[None]*26
        self.isEndOfWord=False
class Trie:
    def __init__(self):
        self.root=TrieNode()
    def insert(self,key):
        # initializing the curr pointer to thee root node
        curr=self.root
        for c in key:
            index=ord(c)-ord('a')
            if curr.children[index] is None:
                newNode=TrieNode()
                curr.children[index]=newNode
            curr=curr.children[index]
        curr.isEndOfWord=True
    def search(self,key):
        curr=self.root
        for c in key:
            index=ord(c)-ord('a')
            if curr.children[index] is None:
                return False
            curr=curr.children[index]
        return curr.isEndOfWord

    def isprefix(self,key):
        curr=self.root
        for c in key:
            index=ord(c)-ord('a')
            if curr.children[index] is None:
                return False
            curr=curr.children[index]
        return True

    def delete(self, word: str) -> None:
        # Recursively delete and prune nodes bottom-up
        def _delete(node: TrieNode, index: int) -> bool:
            # If we ran out of characters
            if index == len(word):
                # Word not present as full word
                if not node.is_end_of_word:
                    return False  # no pruning signal upward
                # Unmark end; decide whether this node can be pruned
                node.is_end_of_word = False
                return len(node.children) == 0

            ch = word[index]
            child = node.children.get(ch)
            if child is None:
                # Word path not found: nothing to delete
                return False

            # Recurse to child
            should_delete_child = _delete(child, index + 1)

            # If child can be pruned, remove it from children
            if should_delete_child:
                del node.children[ch]

            # Tell parent whether current node can be pruned:
            # only if it's not terminal and has no children
            return (not node.is_end_of_word) and (len(node.children) == 0)

        _delete(self.root, 0)

if __name__ == '__main__':
    trie=Trie()
    arr=["and", "ant", "do", "dad"]
    for s in arr:
        trie.insert(s)
    searchKeys=["do", "gee", "bat"]
    for s in searchKeys:
        if trie.search(s):
            print("true", end=" ")
        else:
            print("false", end=" ")
    print()
    prefixkeys=["ge", "ba", "do", "de"]
    for s in prefixkeys:
        if trie.isprefix(s):
            print("true", end=" ")
        else :
            print("false", end=" ")


