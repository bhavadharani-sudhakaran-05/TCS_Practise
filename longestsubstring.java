import java.util.*;

public class longestsubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "abcabcbb";
        HashSet<Character> hp = new HashSet<>();
        int j = 0;
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            while (hp.contains(s.charAt(i))) {
                hp.remove(s.charAt(j));
                j++;
            }
            hp.add(s.charAt(i));
            max = Math.max(i - j + 1, max);
        }
        System.out.println(max);
    }
}
