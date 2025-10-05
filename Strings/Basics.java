package Strings;
import java.util.*;
public class Basics {
        public static void main(String[] args) {

        //how to write string
        String name = "Saniya";
        System.out.println(name);
        String str = new String("sanii");
        System.out.println(str);

        //how to input a string from user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your string: ");
        String str1 = sc.nextLine();
        System.out.println(str1);

        //.length()function
        System.out.println("Length of string is: "+str1.length());

        //concatenation
        String firstname = "Saniya";
        String lastname = "Singhal";
        String fullname = firstname + " " + lastname;
        System.out.println("Fullname is: " +fullname);

        //.charAt()
        System.out.println("First character of string is: "+fullname.charAt(7));
        sc.close();

        //compare to
        String str2 = "SANIYA";
        String str3 = "SANIYA";
        String str4 = new String("SANIYA");

        if(str2==str3){
            System.out.println("String are equal");
        } else{
            System.out.println("String are not equal");
        }


         if(str2==str4){
            System.out.println("String are equal");
        } else{
            System.out.println("String are not equal");
        }

        //.equals 
        if(str2.equals(str4)){
            System.out.println("String are equal");
        } else{
            System.out.println("String are not equal");
        }


    }
}

