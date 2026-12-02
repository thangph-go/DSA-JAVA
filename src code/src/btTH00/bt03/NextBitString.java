package btTH00.bt03;
import java.util.Scanner;

public class NextBitString {
    static void nextBitString(String s) {
        char[] a = s.toCharArray();
        for (int i = a.length - 1; i >= 0; i--) {
            if(a[i] == '0') {
                a[i] = '1';
                System.out.println(new String(a));
                return;
            } else {
                a[i] = '0';
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int anInt = scanner.nextInt();
        scanner.nextLine();
        while(anInt > 0) {
            String s = scanner.nextLine();
            nextBitString(s);
            anInt--;
        }
    }
}
