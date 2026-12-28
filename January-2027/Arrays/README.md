# ArrayAnalyzer

A Java CLI program for basic array operations with input checks and overflow safety.

## Methods
- `printArray(int[] arr)` – prints elements
- `calculateSum(int[] arr)` – returns `long` sum to avoid overflow
- `calculateAverage(int[] arr)` – average using `calculateSum`
- `findLargest(int[] arr)` / `findSmallest(int[] arr)` – min and max values
- `findSecondLargestDistinct(int[] arr)` – second largest distinct number
- `evenCount(int[] arr)` – count of even numbers
- `linearSearch(int[] arr, int target)` – finds index or `-1`
- `reverseInPlace(int[] arr)` – reverses array in place

## Run
javac ArrayAnalyzer.java
java ArrayAnalyzer