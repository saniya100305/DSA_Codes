public class Product {
    public static int calcProduct(int a, int b){
        int product = a * b;
        return product;
    }
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
       int multiply = calcProduct(a, b);
       System.out.println(multiply);

    }
}
