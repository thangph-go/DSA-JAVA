package TH02.BT05;

import java.util.Arrays;
import java.util.Scanner;

public class BT05 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt();
            int X = sc.nextInt();

            Integer[] a = new Integer[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a, (u, v) ->
                    Integer.compare(
                            Math.abs(X - u),
                            Math.abs(X - v)
                    )
            );

            for (int i = 0; i < n; i++) {
                System.out.print(a[i] + " ");
            }

            System.out.println();
        }
    }
}
