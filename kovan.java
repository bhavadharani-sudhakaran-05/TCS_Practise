import java.util.*;

public class kovan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 2, 3, 4, 5, 4, 3, 2, 4, 3, 2 };
        int key = 2;
        HashMap<Integer, Integer> hp = new HashMap<>();
        TreeSet<Integer> t = new TreeSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (hp.containsKey(arr[i])) {
                hp.put(arr[i], hp.get(arr[i]) + 1);
            } else {
                hp.put(arr[i], 1);
            }
            if (hp.get(arr[i]) > key) {
                t.add(arr[i]);
            }
        }
        System.out.print(t);
    }
}