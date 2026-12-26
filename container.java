import java.util.*;

public class container {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        int max = Integer.MIN_VALUE;
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int area = Math.min(arr[left], arr[right]);
            area = area * (right - left);
            max = Math.max(area, max);
            if (arr[left] < arr[right]) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println(max);
    }
}
