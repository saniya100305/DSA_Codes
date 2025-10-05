package Loops;

public class ReverseNumb {
    public static void main(String[] args) {
       int n = 10032005;
       while(n>0){
       int lastdigit = n%10;
       System.out.print(lastdigit);
       n/=10;
       }
    }
}
