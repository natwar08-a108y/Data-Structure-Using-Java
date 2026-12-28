public class DigitSum{
    public static void main(String[] args){
        int n = Digitsum(-456);
        System.out.println(n);
    }
    public static int Digitsum(int n){
        if (n == 0){
            return 0;
        } 
        return n%10 + Digitsum(n / 10);
    }
}