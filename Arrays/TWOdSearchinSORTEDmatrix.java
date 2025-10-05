//leetcode--74
public class TWOdSearchinSORTEDmatrix {
    public static boolean searchMatrix(int[][] matrix, int target) {
       int row = 0;
       int col = matrix.length-1;
       while(row<matrix.length && col>=0){
        if(matrix[row][col]==target){
            System.out.println("found target at:"+"(" + row+ ","+ col + ")");
            return true;
        }
        else if(target < matrix[row][col]){
            //left
            col--;
        } else{
            //right
            row++;
        }
       }
       System.out.println("NOT FOUND");
       return false;
    }
    public static void main(String[] args) {
        int [][] matrix = {
            {1, 3, 5},
            {10, 11, 16},
            {23, 30, 34}
        };
        int target = 16;
        searchMatrix(matrix, target);

    }
}
