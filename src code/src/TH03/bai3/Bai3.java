package TH03.bai3;

import java.util.*;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];
            int[] left = new int[n];
            int[] right = new int[n];
            int[] st = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int top = -1;

            for (int i = 0; i < n; i++) {
                while (top >= 0 && a[st[top]] >= a[i]) {
                    top--;
                }

                left[i] = (top == -1) ? -1 : st[top];

                st[++top] = i;
            }

            top = -1;

            for (int i = n - 1; i >= 0; i--) {
                while (top >= 0 && a[st[top]] >= a[i]) {
                    top--;
                }

                right[i] = (top == -1) ? n : st[top];

                st[++top] = i;
            }

            int ans = 0;

            for (int i = 0; i < n; i++) {
                int width = right[i] - left[i] - 1;

                if (width >= a[i]) {
                    ans = Math.max(ans, a[i]);
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}

