package thuat_toan_sinh;

import java.util.Scanner;

public class NextCombination {
    static void next(int[] x, int n, int k) {
        int i = k - 1;
        while(i >= 0 && x[i] == n - k + i + 1) {
            i--;
        }

        if(i >= 0) {
            x[i]++;
            for(int j = i + 1; j < k; j++) {
                x[j] = x[j-1] + 1;
            }
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        for(int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int[] x = new int[k];
            for(int j = 0; j < k; j++) {
                x[j] = scanner.nextInt();
            }
            next(x, n, k);
            for(int y = 0; y < k; y++) {
                System.out.print(x[y] + " ");
            }
            System.out.println();

        }
    }
}
