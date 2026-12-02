package TH02.BT11;

import java.util.Scanner;

public class BT11 {

    static int n;
    static char[] a;

    static void backtrack(int pos) {
        if (pos == n) {
            System.out.print(new String(a) + " ");
            return;
        }

        a[pos] = 'A';
        backtrack(pos + 1);

        a[pos] = 'B';
        backtrack(pos + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            n = sc.nextInt();

            a = new char[n];

            backtrack(0);

            System.out.println();
        }
    }
}
