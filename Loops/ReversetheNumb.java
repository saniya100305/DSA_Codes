package Loops;

public class ReversetheNumb {
     public static void main(String[] args) {
       int n = 10032005;
       int rev = 0;
       while(n>0){
       int lastdigit = n%10;
        rev = (rev*10)+lastdigit;
       n/=10;
       }
       System.out.println(rev);
    }
}
