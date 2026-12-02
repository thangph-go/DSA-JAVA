package codeptit.DSA01013;

import java.util.Scanner;

public class DSA01013 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T > 0) {
            String gray = scanner.next();
            char[] chars = new char[gray.length()];
            chars[0] = gray.charAt(0);

            for(int i = 1; i < chars.length; i++) {
                if(chars[i - 1] == gray.charAt(i)) {
                    chars[i] = '0';
                } else {
                    chars[i] = '1';
                }
            }
            System.out.println(new String(chars));

            T--;
        }
    }
}
