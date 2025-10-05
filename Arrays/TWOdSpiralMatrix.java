public class TWOdSpiralMatrix {
    public static void printSpiralMatrix(int matrix[][]){
        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length - 1;
        int endCol = matrix[0].length - 1;

        //loop
        while(startRow<=endRow && startCol<=endCol){
            //top
            for(int j = startCol; j<=endCol; j++){
                System.out.print(matrix[startRow][j] + " ");
            }

            //right
            for(int i = startRow+1; i<=endRow; i++){
                System.out.print(matrix[i][endCol] + " ");
            }

            //bottom
            for(int j = endCol-1; j>=startCol; j--){
                if(startRow==endRow){  //for odd n condition qunki top or bottom ek he ho jayega to 2 baar print ho skta h middle number isliy jab top m print ho gaya to hum bottom m break ki condition lagayenge
                    break;
                }
                System.out.print(matrix[endRow][j] + " ");
            }

            //left
            for(int i = endRow-1; i>=startRow+1; i--){
                 if(startCol==endCol){  //for odd n condition qunki left or right ek he ho jayega to 2 baar print ho skta h middle number isliy jab right m print ho gaya to hum left m break ki condition lagayenge
                    break;
                }
                System.out.print(matrix[i][startCol] + " ");
            }
            startCol++;
             startRow++;
            endCol--;
             endRow--;
    }
    System.out.println();
    }


        
    public static void main(String args[]){
        int matrix [][]= {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };
       printSpiralMatrix(matrix);
    }
}
