public class ArrayStats {

    public static void printStats(int[] scores){
        //calculate sum
        long sum = 0;
        for (int i=0; i<scores.length;i++){
            sum+=scores[i];
        }
        
        //calculate average
        double avg = (double)sum / scores.length;

        //find min and max
        int max = scores[0];
        int min = scores[0];

        for (int i=1; i<scores.length; i++){
            if (scores[i]<min){
                min = scores[i];
            }
            if (scores[i]>max){
                max = scores[i];
            }
        }

        //evencount and oddcount
        int evenCount = 0;
        int oddCount = 0;
        for (int i=0; i<scores.length; i++){
            if (scores[i]%2==0){
                evenCount+=1;
            }
            else{
                oddCount+=1;
            }
        }

        //printing all
        System.out.println("Sum: "+sum);
        System.out.println("Average: "+avg);
        System.out.println("Min value: "+min);
        System.out.println("Max value: "+max);
        System.out.println("Even count: "+evenCount);
        System.out.println("Odd count: "+oddCount);
    }

    public static void main(String[] args){
        int[] scores = {45, 78, 92, 60, 88};
        printStats(scores);
    }
}
