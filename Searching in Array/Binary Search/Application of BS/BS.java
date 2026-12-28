public class BS {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 55, 66, 78};
        int target = 78;
        System.out.println(search(arr, target, 0, arr.length - 1));
    }

    static int search(int[] arr, int target, int s, int e) {
        if (s > e) {
            return -1;
        }
        int m = s + (e - s) / 2;
        if (arr[m] == target) {
            return m;
        }
        if (target < arr[m]) {
            return search(arr, target, s, m - 1);
        }
        return search(arr, target, m + 1, e);
    }
}
/*
Short Dry run:
arr = {1, 2, 3, 4, 55, 66, 78} Target 78
start = 0 & End = 6
Mid = 3 
since, 4 < 78 search(arr, 78, 4, 6)
m = 5
66 < 78  search(arr, 78, 6, 6)
m = 6 
78 == 78 return m = 6 to previous calls and finally return back
*/