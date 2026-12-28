import java.util.*;

public class three {
    public static void main(String[] args) {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] sb = s.split(" ");
        int[] arr = new int[sb.length];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(sb[i]);
        }
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (a.contains(arr[i])) {
                System.out.println("Yes");
                return;
            }
        }
        System.out.println("No");
    }
}
