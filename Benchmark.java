import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class Benchmark {

    private static final int RUNS = 5;        // measured trials per test (course minimum = 5)
    private static final int WARM_UP = 10;    // warm-up rounds (excluded from results)
    private static final long SEED = 42;      // fixed seed -> reproducible random arrays

    private static final int[] SIZES = {100, 500, 1000, 5000, 10000};
    private static final String[] PATTERNS = {"Sorted", "Reverse", "Random"};

    public static void runBenchmark() {

        warmUpJvm();

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter("benchmark_results.csv"))) {

            writer.write("Input Size,Pattern,Algorithm,"
                    + "Trial 1 (ns),Trial 2 (ns),Trial 3 (ns),Trial 4 (ns),Trial 5 (ns),"
                    + "Mean (ns)");
            writer.newLine();

            for (int size : SIZES) {
                System.out.println("\nInput Size: " + size);
                for (String pattern : PATTERNS) {
                    testPattern(size, pattern, writer);
                }
            }

            System.out.println("\nCSV file saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving CSV file: " + e.getMessage());
        }
    }

    // Warm-up on ALL sizes and patterns so the JIT compiler is ready
    // before any measured run. Results are thrown away.
    private static void warmUpJvm() {
        for (int round = 0; round < WARM_UP; round++) {
            for (int size : SIZES) {
                for (String pattern : PATTERNS) {
                    int[] base = generateArray(size, pattern);
                    InsertionSort.sort(base.clone());
                    MergeSort.sort(base.clone());
                }
            }
        }
    }

    private static void testPattern(int size, String pattern, BufferedWriter writer)
            throws IOException {

        int[] original = generateArray(size, pattern);

        // Reference answer used to check correctness of both algorithms
        int[] expected = original.clone();
        Arrays.sort(expected);

        long[] insertionTimes = new long[RUNS];
        long[] mergeTimes = new long[RUNS];

        for (int i = 0; i < RUNS; i++) {

            // Cloning is done OUTSIDE the timed section
            int[] arr1 = original.clone();
            int[] arr2 = original.clone();

            long start, end;

            // Alternate execution order to reduce order bias
            if (i % 2 == 0) {
                start = System.nanoTime();
                InsertionSort.sort(arr1);
                end = System.nanoTime();
                insertionTimes[i] = end - start;

                start = System.nanoTime();
                MergeSort.sort(arr2);
                end = System.nanoTime();
                mergeTimes[i] = end - start;
            } else {
                start = System.nanoTime();
                MergeSort.sort(arr2);
                end = System.nanoTime();
                mergeTimes[i] = end - start;

                start = System.nanoTime();
                InsertionSort.sort(arr1);
                end = System.nanoTime();
                insertionTimes[i] = end - start;
            }

            if (!Arrays.equals(arr1, expected) || !Arrays.equals(arr2, expected)) {
                throw new IllegalStateException(
                        "Sorting error: size=" + size + ", pattern=" + pattern);
            }
        }

        double insertionMean = mean(insertionTimes);
        double mergeMean = mean(mergeTimes);

        System.out.println("\nPattern: " + pattern);
        System.out.println("Insertion Sort trials (ns): " + Arrays.toString(insertionTimes)
                + "  mean = " + insertionMean);
        System.out.println("Merge Sort trials (ns):     " + Arrays.toString(mergeTimes)
                + "  mean = " + mergeMean);

        writeRow(writer, size, pattern, "Insertion Sort", insertionTimes, insertionMean);
        writeRow(writer, size, pattern, "Merge Sort", mergeTimes, mergeMean);
    }

    private static void writeRow(BufferedWriter writer, int size, String pattern,
                                 String algorithm, long[] times, double mean)
            throws IOException {

        StringBuilder sb = new StringBuilder();
        sb.append(size).append(',').append(pattern).append(',').append(algorithm);
        for (long t : times) {
            sb.append(',').append(t);
        }
        sb.append(',').append(mean);

        writer.write(sb.toString());
        writer.newLine();
    }

    private static double mean(long[] values) {
        long sum = 0;
        for (long v : values) {
            sum += v;
        }
        return sum / (double) values.length;
    }

    private static int[] generateArray(int size, String pattern) {

        int[] arr = new int[size];

        if (pattern.equals("Sorted")) {
            for (int i = 0; i < size; i++) {
                arr[i] = i;
            }
        } else if (pattern.equals("Reverse")) {
            for (int i = 0; i < size; i++) {
                arr[i] = size - i;
            }
        } else {
            Random random = new Random(SEED + size); // same array every program run
            for (int i = 0; i < size; i++) {
                arr[i] = random.nextInt(10000);
            }
        }

        return arr;
    }
}
