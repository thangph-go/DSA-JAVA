package thuat_toan_sinh;
import java.util.Scanner;

public class NextBitString {
    static void display(String input) {
        char[] chars = input.toCharArray();
        for(int i = chars.length - 1; i >= 0; i--) {
            if(chars[i] == '0') {
                chars[i] = '1';
                System.out.println(new String(chars));
                return;
            } else {
                chars[i] = '0';
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int test = scanner.nextInt();

        for(int j = 0; j < test; j++) {
            String input = scanner.next();
            display(input);
        }
    }
}
