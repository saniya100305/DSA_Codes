package Strings;
import java.util.*;
public class palindrome {
    public static boolean isPalindrome(String str){
        for(int i = 0; i<str.length()/2; i++){
            if(str.charAt(i)!=str.charAt(str.length()-i-1)){  //not a palindrome condition ye != isliy qunki jaha b = nahi hue char wahi se pata chal jayega ki palindrome nahi hai....
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        System.out.println(isPalindrome(str));

        sc.close();

    }
}
