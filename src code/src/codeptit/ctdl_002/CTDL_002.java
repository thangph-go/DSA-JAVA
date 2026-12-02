package codeptit.ctdl_002;

import java.util.ArrayList;
import java.util.Scanner;

public class CTDL_002 {
    static int n;
    static int k;
    static int[] a;

    static int count = 0;
    static ArrayList<Integer> current = new ArrayList<>();
    static ArrayList<String> result = new ArrayList<>();

    static void backtrack(int index, int sum) {
        if (sum == k) {
            StringBuilder sb = new StringBuilder();

            for (int x : current) {
                sb.append(x).append(" ");
            }

            result.add(sb.toString().trim());
            count++;
            return;
        }

        if (index == n || sum > k) {
            return;
        }

        current.add(a[index]);
        backtrack(index + 1, sum + a[index]);

        current.remove(current.size() - 1);
        backtrack(index + 1, sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        k = sc.nextInt();
        a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        backtrack(0, 0);

        for (int i = result.size() - 1; i >= 0; i--) {
            System.out.println(result.get(i));
        }

        System.out.println(count);
    }
}
