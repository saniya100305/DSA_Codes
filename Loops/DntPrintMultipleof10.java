package Loops;
import java.util.*;
public class DntPrintMultipleof10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("Enter n : ");
            int n = sc.nextInt(); 
            if(n%10==0){
                break;
            }
            System.out.println(n);
        }while(true);
        sc.close();
}
}