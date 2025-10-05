public class MaxSubarraySumBruteForce {
    public static void printSubarraySum(int arr[]){
        int Currsum = 0;
        int maxSum = Integer.MIN_VALUE;


        for(int i = 0; i<arr.length; i++){
            int start = i;
            for(int j = i; j<arr.length; j++){
                int end = j;
                Currsum = 0;
                for(int k = start; k<=end; k++){
                    Currsum +=arr[k];
                }
                System.out.println(Currsum);
                if(maxSum < Currsum){
                    maxSum = Currsum;        
                        }
            }
        }
        System.out.println("Max sum is: " + maxSum);
    }

    public static void main(String args[]){
        int arr[] = {1, -2, 6, -1, 3};
        printSubarraySum(arr);
    }
}
