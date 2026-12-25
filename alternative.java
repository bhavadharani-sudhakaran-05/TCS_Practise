import java.util.*;

public class alternative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 1, 2, -3, -4, 5, -6 };
        ArrayList<Integer> ar = new ArrayList<>();
        ArrayList<Integer> r = new ArrayList<>();
        int ke = 0;
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                ar.add(arr[i]);
            } else {
                r.add(arr[i]);
            }
        }
        while ((ke < ar.size()) && (j < r.size())) {
            System.out.print(r.get(j) + " ");
            System.out.print(ar.get(ke) + " ");
            ke++;
            j++;
        }
        while (ke < ar.size()) {
            System.out.print(ar.get(ke) + " ");
            ke++;
        }
        while (j < r.size()) {
            System.out.print(ar.get(j) + " ");
            j++;
        }

    }
}