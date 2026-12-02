package thuat_toan_sinh;

import java.util.Scanner;

public class NextPermutation {
    static int[] permutation(int[] x, int n) {
        int i = n - 2;
        while(i >= 0 && x[i] > x[i+1]) {
            i--;
        }

        if(i < 0) {
            return x;
        }

        int j = n - 1;
        while(x[i] > x[j]) {
            j--;
        }

        int temp = x[i];
        x[i] = x[j];
        x[j] = temp;

        int left = i + 1;
        int right = n - 1;
        while(left < right) {
            temp = x[left];
            x[left] = x[right];
            x[right] = temp;
            left--;
            right--;
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while(t > 0) {
            int n = scanner.nextInt();
            int[] x = new int[n];
            for(int i = 0; i < n; i++) {
                x[i] = scanner.nextInt();
            }

            permutation(x, n);
            for(int j = 0; j < n; j++) {
                System.out.print(x[j] + " ");
            }
            System.out.println();
        }
    }
}
