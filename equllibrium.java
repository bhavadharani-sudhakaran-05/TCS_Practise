import java.util.*;

public class equllibrium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1, 7, 3, 6, 5, 6 };
        int left = 0;
        int right = 0;
        int mid = arr.length / 2;
        for (int i = 0; i < arr.length; i++) {
            if (i < mid) {
                left += arr[i];
            } else if (i != mid) {
                right += arr[i];
            }
            if (left == right) {
                System.out.println(arr[mid]);
            }

        }
    }
}
