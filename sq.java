import java.util.*;

public class sq {
    public static void main(String[] args) {
        int[] arr = { -7, -3, 2, 3, 11 };

        int n = arr.length;
        int[] result = new int[n];

        int left = 0;
        int right = n - 1;
        int index = n - 1;

        while (left <= right) {
            int l = Math.abs(arr[left]);
            int r = Math.abs(arr[right]);

            if (l > r) {
                result[index] = l * l;
                left++;
            } else {
                result[index] = r * r;
                right--;
            }

            index--;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}