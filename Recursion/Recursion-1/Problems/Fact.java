public class Fact{
    public static void main(String[] args){
        int ans = fact(-6);
        int ans1 = fact(9);
        System.out.println(ans);
        System.out.println(ans1);
    }
    public static int fact(int a){
        if(a==0 || a==1){
            return 1;
        }
        else if (a<0){
            return -1;
        }
        return a * fact(a-1);
    }
}