public class SecondLargest {

    public static int findSecondLargest(int[] arr){
        if (arr==null || arr.length<2){
            return Integer.MIN_VALUE;
        }

        long largest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;
        for (int i=0; i<arr.length; i++){
            if (arr[i]>largest){
                secondLargest=largest;
                largest=arr[i];
            }
            else if(arr[i]>secondLargest && arr[i]!=largest){
                secondLargest=arr[i];
            }
        }
        if (secondLargest==Long.MIN_VALUE){
            return Integer.MIN_VALUE;
        }
        else{
            return (int) secondLargest;
        }
    }
    
}
