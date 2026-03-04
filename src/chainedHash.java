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


}
