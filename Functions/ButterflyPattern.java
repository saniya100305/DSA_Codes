public class ButterflyPattern {
    public static void butterflie(int n){
        //FIRST HALF
        for (int i = 1; i<=n; i++){
            //stars
            for(int j = 1; j<=i; j++){
                System.out.print("*");
            }
            //spaces
            for(int k = 1; k<=2*(n-i); k++){
                System.out.print(" ");
            }
            //stars
            for(int x = 1; x<=i; x++){
                System.out.print("*");
            }
            System.out.println();
        }
        //Second half (MIRROR IMAGE)
         for (int i = n; i>=1; i--){
            //stars
            for(int j = 1; j<=i; j++){
                System.out.print("*");
            }
            //spaces
            for(int k = 1; k<=2*(n-i); k++){
                System.out.print(" ");
            }
            //stars
            for(int x = 1; x<=i; x++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        butterflie(4);
    }
} 
