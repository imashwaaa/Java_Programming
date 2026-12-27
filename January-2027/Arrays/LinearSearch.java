public class LinearSearch {

    public static int linearSearch(int[] arr, int target){
        if (arr == null){
            return -1;
        }
        for (int  i=0; i<arr.length; i++){
            if (arr[i]==target){
                return i;
            }
        }
        return -1;
    }

    public static int countOccurrences(int[] arr, int target){
        if (arr==null){
            return 0;
        }
        int count = 0;
        for (int i=0; i<arr.length; i++){
            if (arr[i]==target){
                count++;
            }
        }
        return count;
    }

    public static int findLast(int[] arr, int target){
        if (arr==null){
            return -1;
        }
        int lastIndex = arr.length - 1;
        for (int i=lastIndex; i>=0; i--){
            if (arr[i]==target){
                return i;
            }
        }
        return -1;
    }

    public static int findFromIndex(int[] arr, int target, int startIndex){
        if(arr==null || startIndex<0 || startIndex>=arr.length){
            return -1;
        }
        for (int i=startIndex; i<arr.length; i++){
            if (arr[i]==target){
                return i;
            }
        }
        return -1;
    }

    //test cases
    public static void main(String[] args) {
        int[] nums = {4, 9, 15, 9, 22, 9};
        int[] empty = {};

        // linearSearch
        System.out.println("first 9: " + linearSearch(nums, 9));           // 1
        System.out.println("missing: " + linearSearch(nums, 99));          // -1
        System.out.println("empty: " + linearSearch(empty, 9));            // -1
        System.out.println("null: " + linearSearch(null, 9));              // -1

        // countOccurrences
        System.out.println("count 9: " + countOccurrences(nums, 9));       // 3
        System.out.println("count missing: " + countOccurrences(nums, 99)); // 0
        System.out.println("count null: " + countOccurrences(null, 9));    // 0

        // findLast
        System.out.println("last 9: " + findLast(nums, 9));               // 5
        System.out.println("last empty: " + findLast(empty, 9));           // -1
        System.out.println("last null: " + findLast(null, 9));             // -1

        // findFromIndex
        System.out.println("from 2 for 9: " + findFromIndex(nums, 9, 2));  // 3
        System.out.println("from 4 for 9: " + findFromIndex(nums, 9, 4));  // 5
        System.out.println("neg start: " + findFromIndex(nums, 9, -1));    // -1
        System.out.println("oob start: " + findFromIndex(nums, 9, 6));     // -1
        System.out.println("null start: " + findFromIndex(null, 9, 0));    // -1
    }
}