package codeptit.DSA01010;

import java.util.Scanner;

public class DSA01010 {
    static int N, K;
    static int[] a, result;

    static int countDuplicate() {
        int i = 0;
        int j = 0;
        int count = 0;

        while(i < K && j < K) {
            if(result[i] == a[j]) {
                count++;
                i++;
                j++;
            } else if (result[i] > a[j]) {
                j++;
            } else {
                i++;
            }
        }
        return count;
    }

    static int next() {
        int i = K -1;
        while(i >= 0 && a[i] == N - K + i + 1) {
            i--;
        }

        if(i < 0) {
            return K;
        } else {
            for(int cnt = 0; cnt < i; cnt++) {
                result[cnt] = a[cnt];
            }
            result[i] = a[i] + 1;
            for(int j = i + 1; j < K; j++) {
                result[j] = result[j - 1] + 1;
            }
            return K - countDuplicate();
        }
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T > 0) {
            N = scanner.nextInt();
            K = scanner.nextInt();
            a = new int[K];
            for(int i = 0; i < K; i++) {
                a[i] = scanner.nextInt();
            }

            result = new int[K];
            System.out.println(next());
            T--;
        }
    }
}
