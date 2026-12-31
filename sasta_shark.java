import java.util.*;

public class sasta_shark {
    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int res = (a * 100) / 10;
            int res1 = (b * 100) / 20;
            if (res == res1) {
                System.out.println("ANY");
            } else if (res > res1) {
                System.out.println("FIRST");
            } else {
                System.out.println("SECOND");
            }
        }
    }
}
