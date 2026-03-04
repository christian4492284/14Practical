import java.util.*;
public class openHash {

    //class for table entries
    private static class Entry {
        String key;
        String value;
        boolean deleted;

        Entry(String key, String value){
            this.key = key;
            this.value = value;
            this.deleted = false;
        }
    }

    private Entry[] table; // the hash table
    private int tableSize;
    private int numElements;
    private final double MAX_LOAD_FACTOR = 0.95;

    //creates an empty hash table
    public openHash(int size){
        this.tableSize = size;
        this.table = new Entry[size + 1];
        this.numElements = 0;
    }
    //hash function
    public int hash(String key) {
        int hash = 0;
        for (int i = 0; i < key.length(); i++){
            hash = (hash * 31 + key.charAt(i)) % tableSize;
        }
        return hash + 1;
    }
}
