import java.util.*;

public class minimumcoin {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n-- > 0) {
            int t = sc.nextInt();
            int count = 0;
            int[] arr = { 10, 5 };
            boolean found = false;
            for (int i = 0; i < arr.length; i++) {

                if (t >= arr[i]) {
                    found = true;
                    int d = t / arr[i];
                    count += d;
                    t = t % arr[i];
                }

            }
            if (t == 0) {
                System.out.println(count);
            } else {
                System.out.println(-1);
            }

        }
    }
}
