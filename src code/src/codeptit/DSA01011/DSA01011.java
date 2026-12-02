package codeptit.DSA01011;

import java.util.Arrays;
import java.util.Scanner;

public class DSA01011 {
    static int N;
    static String x;
    static int[] a;

    static String next_bit_string() {
        int i = N - 2;
        while(i >= 0 && a[i] >= a[i+1]) {
            i--;
        }

        if(i < 0) {
            return "BIGGEST";
        }

        int j = N - 1;
        while(a[j] <= a[i]) {
            j--;
        }

        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;

        int left = i + 1;
        int right = N - 1;
        while(left < right) {
            temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }

        StringBuilder stringBuilder = new StringBuilder();
        for(int i1: a) {
            stringBuilder.append(i1);
        }

        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T > 0) {
            int test = scanner.nextInt();
            x = scanner.next();
            N = x.length();
            a = new int[N];
            for(int i = 0; i < N; i++) {
                a[i] = x.charAt(i) - '0';
            }
            String result = next_bit_string();

            System.out.println(test + " " + result);

            T--;
        }
    }
}
