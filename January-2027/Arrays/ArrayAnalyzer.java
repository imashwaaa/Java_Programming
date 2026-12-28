import java.util.Arrays;
import java.util.Scanner;

public class ArrayAnalyzer {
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

    //printing all elements
    for(int i=0; i<arr.length; i++){
        System.out.println(arr[i]);
    }

    //sum and average
    long sum = 0;
    double average=0;
    for(int i=0; i<arr.length; i++){
        sum+=arr[i];
    }
    average=(double) sum/arr.length;
    System.out.println(sum);
    System.out.println(average);

    //largest and smallest
    int largest = arr[0];
    int smallest = arr[0];
    for(int i=1; i<arr.length; i++){
        if(arr[i]>largest){
            largest=arr[i];
        }
        if(arr[i]<smallest){
            smallest=arr[i];
        }
    }
    System.out.println("Largest: "+largest);
    System.out.println("Smallest: "+smallest);

    //secondlargest distinct element
    if (arr==null || arr.length<2){
        System.out.println(Integer.MIN_VALUE);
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
            System.out.println(Integer.MIN_VALUE);
        }
        else{
            System.out.println(secondLargest);
        }
    }
    //evencount and oddcount
    int evenCount = 0;
    int oddCount = 0;
    for (int i=0; i<arr.length; i++){
        if (arr[i]%2==0){
            evenCount+=1;
        }
        else{
            oddCount+=1;
        }
    }
    System.out.println("Even count: "+evenCount);
    System.out.println("Odd count: "+oddCount);

    //targetfound
    int target = sc.nextInt();
    boolean found = false;
    for(int i=0; i<arr.length; i++){
        if(arr[i]==target){
            System.out.println("Index: "+i);
            found = true;
            break;
        }
    }
    if(!found){
        System.out.println("Not found");
    }

    //reverse the array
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
    System.out.println(Arrays.toString(arr));

    sc.close();
    }
}
