class Trie {
    node root;
    class node {
        node child[];
        boolean end;
        node() {
            child = new node[26];
            end = false;
        }
    }
    public Trie() {
        root = new node();
    }
    public void insert(String word) {
        node cur = root;
        for(int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if(cur.child[idx] == null) {
                cur.child[idx] = new node();
            }
            cur = cur.child[idx];
        }
        cur.end = true;
    }
    public boolean search(String word) {
        node cur = root;
        for(int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if(cur.child[idx] == null) {
                return false;
            }
            cur = cur.child[idx];
        }
        return cur.end;
    }
    public boolean startsWith(String prefix) {
        node cur = root;
        for(int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if(cur.child[idx] == null) {
                return false;
            }
            cur = cur.child[idx];
        }
        return true;
    }
}