package TH02.BT01;

import java.util.Scanner;

public class BT01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        sc.nextLine();

        while (T-- > 0) {
            String s = sc.nextLine();

            int[] freq = new int[26];

            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;
            }

            int maxFreq = 0;

            for (int i = 0; i < 26; i++) {
                maxFreq = Math.max(maxFreq, freq[i]);
            }

            if (maxFreq > (s.length() + 1) / 2) {
                System.out.println(-1);
            } else {
                System.out.println(1);
            }
        }
    }
}
