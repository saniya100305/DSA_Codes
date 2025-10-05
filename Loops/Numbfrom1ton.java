package Loops;

import java.util.Scanner;
public class Numbfrom1ton {
    public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
    System.out.println("Enter n: ");
    int counter = 1;
    int n = sc.nextInt();
    System.out.println("Numbers are :");
    while(counter<=n){
        System.out.println(counter);
        counter++;
    }
    sc.close();

    }
}

