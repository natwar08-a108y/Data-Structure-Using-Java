public class CountZeros {
    public static void main(String[] args){
      System.out.println(count(300045600));   
    }
    static int count(int n){ // this is function that take input of no.
        return helper(n, 0); // This helper function just help to count the zero we donot have to look for the base again
    }

    private static int helper(int n, int c){
      if(n==0){
        return c; // if no digit then simple return total count 
      } 
      int rem = n % 10;
      if (rem == 0) { 
        return helper(n/10, c+1); // increment the count and divide no. by 10
      }
      return  helper(n/10, c); //else continue by decreasing only n 
    }
}
