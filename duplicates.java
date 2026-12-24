import java.util.*;

public class duplicates {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = { 3, 2, 1, 2, 3, 4 };
		Set<Integer> st = new HashSet<>();
		for (int i = 0; i < arr.length; i++) {
			if (st.contains(arr[i])) {
				System.out.println(arr[i]);

			} else {
				st.add(arr[i]);
			}
		}
	}
}
