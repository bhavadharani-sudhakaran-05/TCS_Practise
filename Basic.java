import java.util.*;

public class Basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "I am bhava dharani from theni";
        String[] sb = s.split(" ");
        StringBuilder sh = new StringBuilder();
        for (int i = sb.length - 1; i >= 0; i--) {
            String t = sb[i];
            StringBuilder nu = new StringBuilder(t);
            nu.reverse();
            sh.append(nu + " ");
        }
        System.out.println(sh);
    }
}