package TH03.bai6;


import java.util.*;

public class Bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];
            int[] res = new int[n];
            int[] st = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int top = -1;

            for (int i = 0; i < n; i++) {
                while (top >= 0 && a[st[top]] <= a[i]) {
                    top--;
                }

                if (top == -1) {
                    res[i] = i + 1;
                } else {
                    res[i] = i - st[top];
                }

                st[++top] = i;
            }

            for (int i = 0; i < n; i++) {
                System.out.print(res[i] + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}

