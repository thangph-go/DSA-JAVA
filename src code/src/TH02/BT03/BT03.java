package TH02.BT03;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class BT03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);

            BigInteger num1 = BigInteger.ZERO;
            BigInteger num2 = BigInteger.ZERO;

            for (int i = 0; i < n; i++) {
                if (i % 2 == 0) {
                    num1 = num1.multiply(BigInteger.TEN)
                            .add(BigInteger.valueOf(a[i]));
                } else {
                    num2 = num2.multiply(BigInteger.TEN)
                            .add(BigInteger.valueOf(a[i]));
                }
            }

            System.out.println(num1.add(num2));
        }
    }
}
