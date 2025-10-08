
import org.w3c.dom.Node;

class TrieNode {
    
    //Array for child node for each children
    TrieNode[] children;

    //used for indicating the end of children
    boolean isEndOfWord;

    //Constructor
    public TrieNode(){
        // initialising the endofword variable to false
        isEndOfWord=false;
        //initialising every index of the child array as null
        //In Java we do ont have explicity assign nullas the values are assign default as null
        children=new TrieNode[26];
    }

}

public class Trie{

    TrieNode root;

    public Trie(){
        root=new TrieNode();
    }


    //method to insert a key into trie
    public void insert( String key){
         
        //initializing the curr pointer with the root node
        TrieNode curr=root;

        //iterate accross the length of the string
        for (char c: key.toCharArray()){
            //check if the node exists for the current character in the trie
            if(curr.children[c-'a']==null){

                //if node for the current character does not existthen make a new node
                TrieNode newNode=new TrieNode();

                //keep the reference for hte newly created newnode
                curr.children[c-'a']=newNode;

            }
            //Move the current pointer to hte newly created newnode
            curr=curr.children[c-'a'];
        }
        curr.isEndOfWord= true;

    }

    //search a key
    public boolean search(String key){
        //initializing hte current pointer with teh root node
        TrieNode curr= root;

        //iterate accross the length of string
        for (char c:key.toCharArray()){
            if (curr.children[c-'a']==null){
                return false;
            }
            curr=curr.children[c-'a'];

        }
        return curr.isEndOfWord;

    }

    // is prefix as if the string is fould or key then it will not search all hte string
    public boolean isprefix(String key){
        TrieNode current= root;
        for (char c: key.toCharArray()){
            int index=c-'a';
            
            //if character doesn't exist return false
            if (current.children[index]==null){
                return false;
            }
            current=current.children[index];
        }
        return true;
    }

    void delete(String key){
        deleterec(root,key,0)
    }

    private boolean deleterec(TrieNode node,String key,int depth){
        if (node==null){
            return false; //nothing to delete
        }
        
        //base case: reach the end of the key
        if (depth==key.length()){
            if(!node.isEndOfWord){
                //key not present as word , do not delete structure
                return false;
            }

            //unmark this node as end of word
            node.isEndOfWord=false;

            //if node has no children tell parent that it can remove the link
            return hasNoChildren(node);
        }

        //recursion of the child
        int index=key.charAt(depth)-'a';
        TrieNode child=node.children[index];
        boolean shouldDeleteChild=deleterec(child, key, depth+1);

        //if child subtree can be deleted, remove the reference
        if(shouldDeleteChild){
            node.children[index]=null;
        }


        //Decide if this node should be deleted by its parent
        //only if no children remainand its not the end of word

        return !node.isEndOfWord && hasNoChildren(node);

    }

    private boolean hasNoChildren(TrieNode node){
        for (TrieNode ch:node.children){
            if (ch!=null) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Trie trie=new Trie();
        String[] arr={"and","ant","do","dad"};
        for (String s: arr){
            trie.insert(s);
        }
        String[] searchKeys={"do","gee","bat"};
        for (String s: searchKeys){
            if(trie.search(s)){
                System.out.print("true ");
            }
            else {
                System.out.print("false ");
            }
        }
        System.out.println();
        String prefixKeys[]={"ge","ba","de","do"};
        for(String s:prefixKeys){
            if (trie.isprefix(s)){
                System.out.print("true ");
            }
            else {
                System.out.print("false ");
            }
        }
    }

}
