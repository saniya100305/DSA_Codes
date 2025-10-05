public class BinomialCoefficient {
    public static int fact(int n){
        int f = 1;
        for(int i = 1; i<=n; i++){
            f = f * i;
        }
        return f;
    }
    public static int binomial(int n, int r){
        n = fact(n);
        r = fact(r);
       int n_r = fact(n-r);
        int fac =  n/(r*n_r);
        return fac;

    }
    public static void main(String[] args) {
        System.out.println(binomial(5, 2));
    }
}
