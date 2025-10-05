import java.util.*;
public class ArrayOperations {
    public static void main(String[] args) {
        //Create
        int numb [] = new int[50];
        int marks [] = {92, 98, 91};
        System.out.println("Marks1 :"+ marks[1]);

        //length of an array
        System.out.println("Length of array :"+ numb.length);
        System.out.println("Length of array :"+ marks.length);


        //Input
        Scanner sc = new Scanner(System.in);
        String fruits[] = new String[50];
        System.out.println("Enter the fruit1");
        fruits[0] = sc.nextLine();
        System.out.println("Enter the fruit2");
        fruits[1] = sc.nextLine();

        //Output
        System.out.println("fruit 1 is: " + fruits[0]);
        System.out.println("fruit 2 is: " + fruits[1]);
        System.out.println(Arrays.toString(marks)); ///this can also be use to print the content of array....and it will automatically add brackets comma and everything to the output...
        sc.close();

        //Update
        marks[1] = 99;
        System.out.println("Marks1 after update : " + marks[1]);

    }
}
