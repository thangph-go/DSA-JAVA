package codeptit.ctdl_004;

import java.util.Scanner;
import java.util.ArrayList;

public class CTDL_004 {
    static int n, k;
    static int[] a;
    static int count = 0;

    static ArrayList<Integer> current = new ArrayList<>();

    static void backtrack(int start) {
        if(current.size() == k) {
            count++;
            return;
        }

        for (int i=start; i < n; i++) {
            if ( current.isEmpty() || a[i] > current.get(current.size() - 1)) {
                current.add(a[i]);

                backtrack(i + 1);
                current.remove(current.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        n = scanner.nextInt();
        k = scanner.nextInt();

        a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        backtrack(0);
        System.out.println(count);
    }
}
