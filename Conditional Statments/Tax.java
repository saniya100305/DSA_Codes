import java.util.*;
public class Tax {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your income: ");
        int income = sc.nextInt();
        if(income<500000){
            System.out.println("No tax to pay");

        } else if(income>500000 && income<100000){
            System.out.println("tax to pay is: "+ (income*0.2));
        } else{
            System.out.println("tax to pay is: "+ income*0.3);
        }
        sc.close();

    }
}
