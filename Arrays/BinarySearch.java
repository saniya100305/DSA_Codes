public class BinarySearch {
    public static int searchBinary(int arr[], int key){
        int start = 0;
        int end = arr.length - 1;
        while(start<=end){
            int mid = (start+end)/2;

            //comparisons
            if(arr[mid]==key){       //found
                return mid;
        } 
        
        if(key>arr[mid]){
                start = mid + 1;     //right
            } else{
                end = mid - 1;       //left
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10, 12, 14};
        int key = 10;
        System.out.println("key is found at index: "+ searchBinary(arr, key));
    }
}
