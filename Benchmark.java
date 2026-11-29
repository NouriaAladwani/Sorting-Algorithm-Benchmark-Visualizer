import java.util.Random;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Benchmark {

    private static final int RUNS = 5;
    private static final int WARM_UP = 3;

    public static void runBenchmark() {

        int[] sizes = {100, 500, 1000, 5000, 10000};

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter("benchmark_results.csv"))) {

            writer.write("Input Size,Pattern,Insertion Sort (ns),Merge Sort (ns)");
            writer.newLine();

            for (int size : sizes) {

                System.out.println("\nInput Size: " + size);

                testPattern(size, "Sorted", writer);
                testPattern(size, "Reverse", writer);
                testPattern(size, "Random", writer);
            }

            System.out.println("\nCSV file saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving CSV file: " + e.getMessage());
        }
    }

    private static void testPattern(
            int size, String pattern, BufferedWriter writer)
            throws IOException {

        int[] original = generateArray(size, pattern);

        long insertionTotal = 0;
        long mergeTotal = 0;

        // Warm-up
        int warmSize = Math.min(size, 1000);

        for (int i = 0; i < WARM_UP; i++) {

            int[] warmArray = generateArray(warmSize, pattern);

            InsertionSort.sort(warmArray.clone());
            MergeSort.sort(warmArray.clone());
        }

        // Actual measurements
        for (int i = 0; i < RUNS; i++) {

            int[] arr1 = original.clone();
            int[] arr2 = original.clone();

            long start;
            long end;

            if (i % 2 == 0) {

                start = System.nanoTime();
                InsertionSort.sort(arr1);
                end = System.nanoTime();
                insertionTotal += end - start;

                start = System.nanoTime();
                MergeSort.sort(arr2);
                end = System.nanoTime();
                mergeTotal += end - start;

            } else {

                start = System.nanoTime();
                MergeSort.sort(arr2);
                end = System.nanoTime();
                mergeTotal += end - start;

                start = System.nanoTime();
                InsertionSort.sort(arr1);
                end = System.nanoTime();
                insertionTotal += end - start;
            }

            if (!isSorted(arr1) || !isSorted(arr2)) {
                System.out.println("Sorting Error!");
                return;
            }
        }

        double insertionAverage = insertionTotal / (double) RUNS;
        double mergeAverage = mergeTotal / (double) RUNS;

        System.out.println("\nPattern: " + pattern);

        System.out.println("Insertion Sort Average: "
                + insertionAverage + " ns");

        System.out.println("Merge Sort Average: "
                + mergeAverage + " ns");

        writer.write(size + "," + pattern + ","
                + insertionAverage + "," + mergeAverage);

        writer.newLine();
    }

    private static int[] generateArray(int size, String pattern) {

        int[] arr = new int[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(10000);
        }

        if (pattern.equals("Sorted")) {

            for (int i = 0; i < size; i++) {
                arr[i] = i;
            }

        } else if (pattern.equals("Reverse")) {

            for (int i = 0; i < size; i++) {
                arr[i] = size - i;
            }
        }

        return arr;
    }

    private static boolean isSorted(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }

        return true;
    }
}