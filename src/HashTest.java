import java.text.*;
import java.util.*;

public class HashTest {
    // Constants as specified in the practical
    public static final int N = 1 << 20;           // 2^20 = 1,048,576
    public static final int EXPERIMENT_SIZE = 950000;  // Use first 950,000
    public static final int TABLE_SIZE = 1000003;  // Prime number > 950,000
    public static final int REPETITIONS = 30;      // Run each test 30 times

    public static void main(String[] args){
        DecimalFormat df = new DecimalFormat("0.00");

        System.out.println("PRACTICAL 14: Open Hashing vs Chained Hashing");

        //Generate the data
        System.out.println("\n Generating data...");
        DataGenerator.Pair[] allData = DataGenerator.generateData();

        //Take first 950, 000
        DataGenerator.Pair[] data = Arrays.copyOf(allData, EXPERIMENT_SIZE);
        System.out.println("\nUsing first " + EXPERIMENT_SIZE + " key-value pairs");

        //Test different load factors (75% to 95% in 5% steps)
        double[] loadFactors = {0.75, 0.80, 0.85, 0.90, 0.95};

        System.out.println("\n....Timing experiments....");
        System.out.println("\n" + "-".repeat(70));
        System.out.printf("%-10s %-20s %-20s %-20s\n",
                "Load%", "Open Hash (ms)", "Chained Hash (ms)", "Difference");
        System.out.println("-".repeat(70));

        for (double loadFactor : loadFactors) {
            // Calculate how many items to insert for this load factor
            int numToInsert = (int)(TABLE_SIZE * loadFactor);

            System.out.printf("%-10.0f", loadFactor * 100);

            // Time open hashing
            double openTime = timeOpenHashing(data, numToInsert);
            System.out.printf(" %-20.2f", openTime);

            // Time chained hashing
            double chainedTime = timeChainedHashing(data, numToInsert);
            System.out.printf(" %-20.2f", chainedTime);

            // Difference (negative means chained is faster)
            System.out.printf(" %-20.2f\n", chainedTime - openTime);
        }
        System.out.println("-".repeat(70));
        System.out.println("\nExperiment complete!");
    }
    //time open hashing insertions
    private static double timeOpenHashing(DataGenerator.Pair[] data, int numToInsert) {
        double totalTime = 0;

        for (int rep = 0; rep < REPETITIONS; rep++) {
            openHash table = new openHash(TABLE_SIZE);

            long start = System.currentTimeMillis();
            for (int i = 0; i < numToInsert; i++) {
                table.insert(data[i].key, data[i].value);
            }
            long end = System.currentTimeMillis();

            totalTime += (end - start);
        }

        return totalTime / REPETITIONS;
    }

    //time chained hashing insertions
    private static double timeChainedHashing(DataGenerator.Pair[] data, int numToInsert) {
        double totalTime = 0;

        for (int rep = 0; rep < REPETITIONS; rep++) {
            chainedHash table = new chainedHash(TABLE_SIZE);

            long start = System.currentTimeMillis();
            for (int i = 0; i < numToInsert; i++) {
                table.insert(data[i].key, data[i].value);
            }
            long end = System.currentTimeMillis();

            totalTime += (end - start);
        }

        return totalTime / REPETITIONS;
    }
//done
}
