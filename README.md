Sorting Algorithm Benchmark Visualizer
CCS 270 – Data Structures and Algorithms, Fall 2026
Abdullah Al Salem University – College of Systems and Computer Engineering
Project Overview
This project compares two sorting algorithms, Insertion Sort and Merge Sort, in Java.
It measures their execution time on different input sizes and input patterns and
compares the results with the theoretical Big-O complexity.
Algorithms
Insertion Sort: best case O(n), average and worst case O(n^2), space O(1)
Merge Sort: O(n log n) in all cases, auxiliary space O(n)
Input Sizes and Patterns
Sizes: 100, 500, 1,000, 5,000, 10,000 elements
Patterns: Sorted, Reverse, Random (fixed seed, so results are reproducible)
Benchmark Method
10 warm-up rounds (discarded) over all sizes and patterns
5 measured trials for each size, pattern, and algorithm
Time measured with System.nanoTime(); array cloning is outside the timed section
Execution order of the two algorithms alternates between trials
Every result is checked against Arrays.sort()
All trials and the mean (in nanoseconds) are saved in benchmark_results.csv
Project Files
Main.java: starts the benchmark
Benchmark.java: generates inputs, measures time, verifies results, writes the CSV
InsertionSort.java: Insertion Sort implementation
MergeSort.java: Merge Sort implementation
SortTests.java: correctness tests (normal, boundary, and invalid inputs)
benchmark_results.csv: results of the final run
How to Run
Download or clone the repository.
Open the project in IntelliJ IDEA.
Keep all .java files in the same source folder.
Run Main.java and wait for "Benchmark Completed!".
Open benchmark_results.csv to see all trials and means.
(Optional) Run SortTests.java to see the correctness tests.
Technologies
Java, IntelliJ IDEA, Windows
Team
Nouria Aladwani, Muneerah Almutairi, Hajar Alenzi, Aljawharah Alazmi
