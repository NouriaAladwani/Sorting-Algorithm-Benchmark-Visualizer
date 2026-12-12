import java.util.Arrays;

// Run this class separately (it has its own main) and copy the output
// into the correctness table in Section 7 of the report.
public class SortTests {

    public static void main(String[] args) {

        System.out.println("Test | Expected | Observed (Insertion / Merge)");
        System.out.println("------------------------------------------------");

        check("Normal unsorted", new int[]{5, 2, 9, 1, 7, 3});
        check("Already sorted", new int[]{1, 2, 3, 4, 5});
        check("Reverse sorted", new int[]{5, 4, 3, 2, 1});
        check("Duplicates", new int[]{4, 2, 4, 2, 4, 1});
        check("Negative numbers", new int[]{3, -1, 0, -5, 2});
        check("All equal", new int[]{7, 7, 7, 7});
        check("Single element", new int[]{42});
        check("Empty array", new int[]{});
        check("Two elements", new int[]{9, 3});

        // Invalid input: null array
        System.out.print("Null array | exception | ");
        System.out.println(throwsException(true) + " / " + throwsException(false));
    }

    private static void check(String name, int[] input) {
        int[] expected = input.clone();
        Arrays.sort(expected);

        int[] a = input.clone();
        int[] b = input.clone();
        InsertionSort.sort(a);
        MergeSort.sort(b);

        String r1 = Arrays.equals(a, expected) ? "PASS" : "FAIL";
        String r2 = Arrays.equals(b, expected) ? "PASS" : "FAIL";

        System.out.println(name + " | " + Arrays.toString(expected)
                + " | " + r1 + " / " + r2);
    }

    private static String throwsException(boolean insertion) {
        try {
            if (insertion) {
                InsertionSort.sort(null);
            } else {
                MergeSort.sort(null);
            }
            return "no exception";
        } catch (NullPointerException e) {
            return "NullPointerException";
        }
    }
}
