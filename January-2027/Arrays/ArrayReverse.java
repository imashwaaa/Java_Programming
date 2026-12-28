public class ArrayReverse {

    public static void reverseInPlace(int[] arr){
        if (arr==null || arr.length<=1){
            return;
        }

        int left=0;
        int right=arr.length-1;
        int temp;

        while (left<right) {
            temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] odd = {10, 20, 30, 40, 50};
        int[] even = {1, 2, 3, 4};
        int[] single = {7};
        int[] empty = {};

        reverseInPlace(odd);
        reverseInPlace(even);
        reverseInPlace(single);
        reverseInPlace(empty);
        reverseInPlace(null);

        System.out.println(java.util.Arrays.toString(odd));    // [50, 40, 30, 20, 10]
        System.out.println(java.util.Arrays.toString(even));   // [4, 3, 2, 1]
        System.out.println(java.util.Arrays.toString(single)); // [7]
        System.out.println(java.util.Arrays.toString(empty));  // []
    }
}