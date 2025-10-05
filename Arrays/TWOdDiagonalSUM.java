public class TWOdDiagonalSUM{
    public static int diagonalSum(int[][] mat) {
        int sum = 0;
       // for(int i = 0; i<mat.length; i++){   time complexity is O(n^2)----BRUTE FORCE APPROACH
         //   for(int j = 0; j<mat.length; j++){
           //     if(i == j){
             //       sum += mat[i][j];
            //      } else if(i+j == mat.length-1){
           //      sum += mat[i][j];
            // } 
          // }

          //OPTIMIZED APPROACH\  time complexity -- O(n)
          for(int i = 0; i<mat.length; i++){
            //primary diagonal
            sum += mat[i][i];
            if(i != mat.length-i-1){ //secondary diagonal
                sum += mat[i][mat.length-i-1];
          }
    }
        return sum;
    }
    public static void main(String args[]){
        int [][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println(diagonalSum(mat));
    }
}
