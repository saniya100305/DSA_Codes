import java.util.Scanner;

public class InputProduct {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of a: ");
        int a = sc.nextInt();
        System.out.println("Enter value of b: ");
        int b = sc.nextInt();
        int Product = a*b;
        System.out.println("Product of a and b is: " + Product);
        sc.close();
    }
}