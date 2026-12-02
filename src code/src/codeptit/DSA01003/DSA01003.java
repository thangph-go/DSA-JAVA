package codeptit.DSA01003;

import java.util.Scanner;

public class DSA01003 {
    static int[] permutation(int[] x, int n) {
        int i = n - 2;
        while(i >= 0 && x[i] >= x[i+1]) {
            i--;
        }

        if(i < 0) {
            for(int j = n - 1; j >= 0; j--) {
                System.out.print(x[j] + " ");
            }
            System.out.println();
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
            left++;
            right--;
        }
        for(int k = 0; k < n; k++) {
            System.out.print(x[k] + " ");
        }
        System.out.println();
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
            t--;
        }
    }
}
