import java.util.*;

public class dupli {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1, 1, 2, 3, 3, 4, 4, 5 };
        int j = 0;
        int k = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            j = i + 1;
            if (arr[i] != arr[j]) {

                arr[k] = arr[i];
                k++;
            }
        }

        if (arr[arr.length - 2] != arr[arr.length - 1]) {
            arr[k] = arr[arr.length - 1];
        }
        for (int l = 0; l <= k; l++) {
            System.out.print(arr[l] + " ");
        }
    }
}
