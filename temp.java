import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        StringBuilder out = new StringBuilder();

        for (int t = 0; t < T; t++) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();

            if (Math.max(A, C) <= B) {
                out.append("Yes\n");
            } else {
                out.append("No\n");
            }
        }

        System.out.print(out.toString());
        sc.close();
    }
}