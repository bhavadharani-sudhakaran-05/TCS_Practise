import java.util.*;

public class twosum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 2, 3, 4, 7, 11, 15 };
        int target = 9;
        int l = 0;
        int h = arr.length - 1;
        while (l <= h) {
            int sum = arr[l] + arr[h];
            if (sum == target) {
                System.out.println(arr[l] + " " + arr[h]);
                return;
            } else if (sum >= target) {
                h--;
            } else {
                l++;
            }
        }
    }
}
