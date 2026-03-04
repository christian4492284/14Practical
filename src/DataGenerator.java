import java.util.*;

public class DataGenerator {

    // N = 2^20 (1 048 576)
    public static final int N = 1 << 20;

    //class to hold a key pair
    public static class Pair {
        public String key;
        public String value;

        public Pair(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

}
