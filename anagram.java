import java.util.*;

public class anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String b = sc.nextLine();
        if (s.length() != b.length()) {
            System.out.println("Not an anagram");
            return;
        }
        HashMap<Character, Integer> hp = new HashMap<>();
        HashMap<Character, Integer> h = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            hp.put(c, hp.getOrDefault(c, 0) + 1);
            char ch = b.charAt(i);
            h.put(ch, h.getOrDefault(ch, 0) + 1);
        }
        if (hp.equals(h)) {
            System.out.println("Anagram");
        } else {
            System.out.println("No");
        }
    }
}