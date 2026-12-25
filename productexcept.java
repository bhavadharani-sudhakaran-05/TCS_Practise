import java.util.*;

public class productexcept {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1, 2, 3, 4 };
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            int sum = 1;

            while (j < arr.length) {
                if (i == j) {
                    j++;
                    continue;
                } else {
                    sum = sum * arr[j];
                    j++;
                }
            }
            j = 0;
            System.out.println(sum + " ");
            sum = 1;
        }
    }
}
