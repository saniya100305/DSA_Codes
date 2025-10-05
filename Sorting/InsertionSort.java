package Sorting;

public class InsertionSort {
    public static void sortInsertly(int[]arr){
        for(int i = 0; i<arr.length-1; i++){   //qunki j=i+1 jab end m phochega to j index out of bound batayega isliy i length-1 tk he jayegaa
            for(int j = i+1; j>0; j--){
                if(arr[j]<arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                } else{
                    break;
                }
            }
        }
    }
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 9};
        sortInsertly(arr);
         //toPrint
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
