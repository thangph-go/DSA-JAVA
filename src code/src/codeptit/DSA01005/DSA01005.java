package codeptit.DSA01005;

import java.util.Scanner;

public class DSA01005 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while( T > 0) {
            int N = scanner.nextInt();
            int[] x = new int[N];
            for(int i = 0; i < N ; i++) {
                x[i] = i + 1;
            }

            while(true) {
                for(int a = 0; a < N ; a++) {
                    System.out.print(x[a]);
                }
                System.out.print(" ");

                int i = N - 2;
                while(i >= 0 && x[i] > x[i+1]) {
                    i--;
                }

                if(i < 0) {
                    break;
                }

                int j = N - 1;
                while(x[i] > x[j]) {
                    j--;
                }

                int temp = x[i];
                x[i] = x[j];
                x[j] = temp;

                int left = i + 1;
                int right = N - 1;
                while(left < right) {
                    temp = x[left];
                    x[left] = x[right];
                    x[right] = temp;
                    left++;
                    right--;
                }
            }
            System.out.println();

            T--;
        }
    }
}
