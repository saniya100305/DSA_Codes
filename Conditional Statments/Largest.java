public class Largest {
    public static void main(String args[]){
        int a = 1;
        int b = 13;
        int c = 6;
        if((a>b) && (a>c)){
            System.out.println("Largest is a: " + a);
        } else if(b>c){
            System.out.println("Largest is b: " +b);
        } else{
            System.out.println("Largest is c: " + c);
        }
    }
}
