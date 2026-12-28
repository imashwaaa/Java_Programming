import java.util.Arrays;
import java.util.Scanner;

public class ArrayAnalyzer {

    //printing all elements
    public static void printArray(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }

    //sum
    public static long calculateSum(int[] arr){
        long sum = 0;
        for(int i=0; i<arr.length; i++){
            sum+=arr[i];
        }
        return sum;
    }

    //average
    public static double calculateAverage(int[] arr){
        return (double)calculateSum(arr)/arr.length;
    }

    //find Largest
    public static int findLargest(int[] arr){
        int largest = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        return largest;
    }

    //find smallest
    public static int findSmallest(int[] arr){
        int smallest = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        return smallest;
    }

    //second largest distinct
    public static int findSecondLargestDistinct(int[] arr){
        if (arr==null || arr.length<2){
        return Integer.MIN_VALUE;
        }

        else{
            long largestD = Long.MIN_VALUE;
            long secondLargest = Long.MIN_VALUE;
            for (int i=0; i<arr.length; i++){
                if (arr[i]>largestD){
                    secondLargest=largestD;
                    largestD=arr[i];
                }
                else if(arr[i]>secondLargest && arr[i]!=largestD){
                    secondLargest=arr[i];
                }
            }
            if (secondLargest==Long.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            else{
                return (int)secondLargest;
            }
        }
    }

    //evencount
    public static int evenCount(int[] arr){
        int evenCount = 0;
        for (int i=0; i<arr.length; i++){
            if (arr[i]%2==0){
                evenCount+=1;
            }
        }
        return evenCount;
    }

    //linear search
    public static int linearSearch(int[] arr, int target){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }

    //reverse array
    public static void reverseInPlace(int[] arr){
        int left=0;
        int right=arr.length-1;
        int temp;
        while(left<right){
            temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
    }

    


public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    if (size <= 0) {
    System.out.println("Invalid size");
    sc.close();
    return;
    }
    int[] arr = new int[size];
    for(int i=0; i<size; i++){
        arr[i]=sc.nextInt();
    }

    printArray(arr);

    long sum = calculateSum(arr);
    double average = calculateAverage(arr);
    System.out.println(sum);
    System.out.println(average);

    System.out.println("Largest: " + findLargest(arr));
    System.out.println("Smallest: " + findSmallest(arr));
    System.out.println(findSecondLargestDistinct(arr));

    int evenCount = evenCount(arr);
    int oddCount = arr.length - evenCount;
    System.out.println("Even count: " + evenCount);
    System.out.println("Odd count: " + oddCount);

    int target = sc.nextInt();
    int index = linearSearch(arr, target);
    if (index != -1) {
        System.out.println("Index: " + index);
    } else {
        System.out.println("Not found");
    }

    reverseInPlace(arr);
    System.out.println(Arrays.toString(arr));

    sc.close();
    }
}
