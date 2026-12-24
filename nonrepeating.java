import java.util.*;

public class nonrepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        LinkedHashMap<Character, Integer> hp = new LinkedHashMap<>();
        for (int i = 0; i < s.length(); i++) {
            hp.put(s.charAt(i), hp.getOrDefault(s.charAt(i), 0) + 1);
        }
        for (char c : hp.keySet()) {
            int num = hp.get(c);
            if (num == 1) {
                System.out.println(c);
                return;
            }
        }
    }
}
