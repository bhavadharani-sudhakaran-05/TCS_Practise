import java.util.*;

public class longestsubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "ababcd";
        HashMap<Character, Integer> hp = new HashMap<>();
        int count = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < s.length(); i++) {
            if (hp.containsKey(s.charAt(i))) {
                count = 0;
                hp.clear();

            }
            hp.put(s.charAt(i), 1);
            count++;

            max = Math.max(count, max);
        }
        System.out.println(max);
    }
}
