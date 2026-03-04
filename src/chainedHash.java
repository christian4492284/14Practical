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
    //insert method for chained hashing
    public void insert(String key, String value) {
        int index = hash(key);

        // Search the linked list at this index
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                // Key found - update value
                entry.value = value;
                return;
            }
        }

        // Key not found - add to END of list
        table[index].add(new Entry(key, value));
        numElements++;
    }

    //lookUp method
    public String lookup(String key) {
        int index = hash(key);

        // Search the linked list
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }

        return null;
    }

    //deletion method
    public boolean delete(String key) {
        int index = hash(key);

        // Search and remove from linked list
        for (Entry entry : table[index]) {
            if (entry.key.equals(key)) {
                table[index].remove(entry);
                numElements--;
                return true;
            }
        }

        return false;
    }


}
