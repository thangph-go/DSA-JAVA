package codeptit.DSA01004;

import java.util.Scanner;

public class DSA01004 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for(int an = 0; an < t; an++) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            int[] a = new int[k];

            for(int i = 0; i< k; i++) {
                a[i] = i + 1;
            }

            while(true) {
                for(int i = 0; i < k; i++) {
                    System.out.print(a[i]);
                }
                System.out.print(" ");

                int x = k - 1;
                while(x >= 0 && a[x] == n - k + x + 1) {
                    x--;
                }

                if(x < 0) {
                    break;
                }

                a[x]++;
                for(int y = x + 1; y < k; y++) {
                    a[y] = a[y - 1] + 1;
                }
            }
            System.out.println();
        }
    }
}
