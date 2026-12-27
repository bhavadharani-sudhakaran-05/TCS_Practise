import java.util.*;

public class airplane {
    public static void main(String[] args) {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int mul = a * 100;
            int sub = mul - b;
            int count = 0;
            if (sub < 0) {
                sub = Math.abs(sub);
                while (sub >= 100) {
                    count++;
                    sub = sub - 100;
                }
                if (sub != 0) {
                    count++;
                }
            }
            System.out.println(count);
        }
    }
}
