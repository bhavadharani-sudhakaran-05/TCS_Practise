import java.util.*;

public class Firstq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 2, 4, 5, 8, 10 };
        int[] ar = { 4, 6, 8, 9 };
        int l = 0, r = 0;
        int sum = 0;
        boolean found = false;
        while (l < arr.length && r < ar.length) {
            while ((arr[l] != ar[r]) && (found)) {
                sum += arr[l];
                sum += arr[r];
                l++;
            }
            if (arr[l] == ar[r]) {
                if (!found) {
                    found = true;
                }
                l++;
                r++;
            }

        }

        System.out.println(sum);
    }
}