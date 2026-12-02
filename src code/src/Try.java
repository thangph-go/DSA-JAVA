
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Try {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int[] a = new int[N];

            for (int i = 0; i < N; i++) {
                a[i] = sc.nextInt();
            }

            List<int[]> rows = new ArrayList<>();

            // Luu hang ban dau
            rows.add(a);

            int len = N;

            // Tao cac hang tiep theo
            while (len > 1) {
                int[] next = new int[len - 1];

                for (int i = 0; i < len - 1; i++) {
                    next[i] = a[i] + a[i + 1];
                }

                rows.add(next);

                a = next;
                len--;
            }

            // In cac hang theo thu tu nguoc
            for (int i = rows.size() - 1; i >= 0; i--) {
                int[] row = rows.get(i);

                System.out.print("[");

                for (int j = 0; j < row.length; j++) {
                    if (j > 0) {
                        System.out.print(" ");
                    }
                    System.out.print(row[j]);
                }

                System.out.print("]");

                if (i > 0) {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
}