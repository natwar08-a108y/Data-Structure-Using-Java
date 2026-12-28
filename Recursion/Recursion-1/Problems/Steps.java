//Leetcode 1342
public class Steps {
    public static void main(String[] args) {
        int step1 = numberOfSteps(123);
        System.out.println(step1);
    }
     public static int numberOfSteps(int num) {
        return helper(num, 0); // Helper function helps to get from 1 argument to multiple argument
     }
     public static int helper(int num, int count){
        if(num == 0){
           return count;
        }
        else if (num%2 != 0){
            return helper(num-1, count+1);
        } 
        return helper(num/2, count+1);
     }
}
