import java.util.Scanner;

public class InputAreaofCircle {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of rad: ");
        float rad= sc.nextFloat();
        float pi = 3.14f;
        float area = rad*rad*pi;
        System.out.println("Area is: " + area);
        sc.close();
    }
}