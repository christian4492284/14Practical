import java.util.*;

public class DataGenerator {

    // N = 2^ 20 (1 048 576)
    public static final int N = 1 << 20;

    //class to hold a key-value pair
    public static class Pair{
        public String key;
        public String value;

        public Pair(String key, String Value){
            this.key = key;
            this.value = value;
        }
    }

    //Generates N key- value pairs
    public static Pair[] generateData(){
        System.out.println("Generating " + N + "key-value pairs");

        //create array with keys 1 to N
        Integer[] keys = new Integer[N];
        for (int i = 0; i < N; i++){
            keys[i] = i + 1;
        }

        //Shuffle the keys
        List<Integer> keyList = Arrays.asList(keys);
        Collections.shuffle(keyList);
        keys = keyList.toArray(new Integer[0]);

        //create pairs with data as String of position
        Pair[] data = new Pair[N];
        for (int i = 0; i < N; i++){
            data[i] = new Pair(
                    String.valueOf(keys[i]),
                    String.valueOf(i + 1)
            );
        }
        return data;
    }


}
