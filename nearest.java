import java.util.*;

class nearest {
    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n-- > 0) {
            int a = sc.nextInt();
            if (a > 50) {
                System.out.println("RIGHT");
            } else {
                System.out.println("LEFT");
            }
        }
    }
}
