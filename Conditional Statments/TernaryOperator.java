public class TernaryOperator {
    public static void main(String args[]){
        int a = 5;
        int b = 3;
        int larger = (a>b) ? a : b;
        System.out.println(larger);

       String type = (a%2==0) ?"even" :"odd" ;
       System.out.println(type);
       
       int marks=67;
       String Result = (marks>=33)? "PASS" : "RESULT";
       System.out.println(Result);

    }
}
