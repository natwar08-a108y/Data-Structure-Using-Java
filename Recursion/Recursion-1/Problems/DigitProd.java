public class DigitProd{
    public static void main(String[] args){
        int n = DigitPro(456);
        System.out.println(n);
    }
    public static int DigitPro(int n){
        if (n == 0){
            return 1;
        } 
        return n%10 * DigitPro(n / 10);
    }
}