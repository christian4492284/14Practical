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

    //Insertion
    public void insert(String key, String value){
        //check if we need to resize
        if ((double) (numElements + 1) / tableSize > MAX_LOAD_FACTOR){
            resize();
        }
        int index = hash(key);
        int startIndex = index;

        //linear probing
        while (table[index] != null && !table[index].deleted){
            if (table[index].key.equals(key)){
                table[index].value = value;
                return;
            }

            //move to the next slot
            index = (index % tableSize) + 1;

            //if the table is full
            if (index == startIndex){
                return;
            }
        }

        //found empty or deleted slot
        table[index] = new Entry(key, value);
        numElements++;
    }

    //lookUp method
    public String lookup(String key) {
        int index = hash(key);
        int startIndex = index;

        while (table[index] !=null){
            if (!table[index].deleted && table[index].key.equals(key)){
                return table[index].value;
            }
            index = (index % tableSize) + 1;
            if (index == startIndex) break;;
        }
        return null;
    }

    //Delete a key (lazy deletion)

    public boolean delete(String key){
        int index = hash(key);
        int startIndex = index;

        while (table[index] != null){
            if (!table[index].deleted && table[index].key.equals(key)){
                table[index].deleted = true;
                numElements--;
                return true;
            }
            index = (index % tableSize) + 1;
            if (index == startIndex) break;
        }
        return false;
    }

    //resize method when load factor gets too high
    private void resize(){
        int newSize = findNextPrime(tableSize * 2);
        openHash newTable = new openHash(newSize);

        //rehash
        for (int i = 1; i <= tableSize; i++) {
            if (table[i] != null && !table[i].deleted){
                newTable.insert(table[i].key, table[i].value);
            }
        }
        //replace the current table with the new one
        this.table = newTable.table;
        this.tableSize = newTable.tableSize;
    }

    //find next prime number
    private int findNextPrime(int n){
        while (!isPrime(n)) {
            n++;
        }
        return n;
    }

    //check if a number is a prime
    private boolean isPrime(int n){
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 ==0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6){
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }

}
