import java.util.*;
public class chainedHash {
    // Inner class for linked list entries
    private static class Entry {
        String key;
        String value;

        Entry(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    private LinkedList<Entry>[] table;
    private int tableSize;
    private int numElements;


    @SuppressWarnings("unchecked")
    public chainedHash(int size) {
        this.tableSize = size;
        this.table = new LinkedList[size + 1];

        for (int i = 1; i <= size; i++){
            table[i] = new LinkedList<>();
        }
        this.numElements = 0;
    }

    //hash function
    public int hash(String key) {
        int hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = (hash * 31 + key.charAt(i)) % tableSize;
        }
        return hash + 1;
    }


}
