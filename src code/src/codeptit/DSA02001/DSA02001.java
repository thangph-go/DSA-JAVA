package codeptit.DSA02001;

import java.util.Scanner;

public class DSA02001 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            int N = scanner.nextInt();
            int[] a = new int[N];
            for(int i = 0; i < N; i++) {
                a[i] = scanner.nextInt();
            }

            int len = N;
            while(len > 0) {
                System.out.print("[");
                for(int i = 0; i < len; i++) {
                    if(i > 0) {
                        System.out.print(" ");
                    }
                    System.out.print(a[i]);
                }
                System.out.println("]");

                if(len == 1) {
                    break;
                }

                for(int i = 0; i < len - 1; i++) {
                    a[i] = a[i] + a[i+1];
                }

                len--;
            }

        }
    }
}
