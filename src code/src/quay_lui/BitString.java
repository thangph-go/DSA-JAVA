package quay_lui;

import javax.security.sasl.SaslClient;
import java.util.Scanner;

public class BitString {
    static char[] chars;
    static int N;

    static void bitString(int i) {
        if(i == N) {
            System.out.println(new String(chars));
            return;
        }

        for(char j = '0'; j < '2'; j++) {
            chars[i] = j;
            bitString(i + 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        chars = new char[N];
        bitString(0);

    }
}
