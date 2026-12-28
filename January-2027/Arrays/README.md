# ArrayAnalyzer

A Java CLI utility for 1D integer array operations, built as part of Phase 1 (Java & DSA foundations) with input guards, overflow safety, and modular helper methods.

## Methods
- `printArray(int[] arr)` – prints elements line by line
- `calculateSum(int[] arr)` – returns `long` sum to prevent `int` overflow
- `calculateAverage(int[] arr)` – computes average by reusing `calculateSum`
- `findLargest(int[] arr)` / `findSmallest(int[] arr)` – minimum and maximum elements
- `findSecondLargestDistinct(int[] arr)` – second largest distinct value (`Integer.MIN_VALUE` fallback when absent)
- `evenCount(int[] arr)` – counts even elements (odd count derived as `arr.length - evenCount`)
- `linearSearch(int[] arr, int target)` – returns first matching index or `-1`
- `reverseInPlace(int[] arr)` – two-pointer in-place reversal

## Run
```bash
javac ArrayAnalyzer.java
java ArrayAnalyzer