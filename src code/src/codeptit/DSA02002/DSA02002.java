package codeptit.DSA02002;

import java.util.Scanner;
import java.lang.StringBuilder;

public class DSA02002 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            int N = scanner.nextInt();
            int[] a = new int[N];
            for(int i = 0; i < N; i++) {
                a[i] = scanner.nextInt();
            }

            String[] result = new String[N];
            int len = N;
            while(len > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("[");
                for(int i = 0; i < len; i++) {
                    if(i > 0) {
                        stringBuilder.append(" ");
                    }
                    stringBuilder.append(a[i]);
                }
                stringBuilder.append("]");

                result[len - 1] = new String(stringBuilder);

                if(len == 1) {
                    break;
                }

                for(int i = 0; i < len - 1; i++) {
                    a[i] = a[i] + a[i+1];
                }

                len--;
            }

//            System.out.print("[");
            for(int i = 0; i < result.length; i++) {
                System.out.print(result[i]);
                if(i < result.length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
//            System.out.print("]");

        }
    }
}
