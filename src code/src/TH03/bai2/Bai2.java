package TH03.bai2;

import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int T = scanner.nextInt();
        scanner.nextLine();

        while (T-- > 0) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println();
                continue;
            }
            String[] words = line.split("\\s+");

            for (int i = words.length - 1; i >= 0; i--) {
                System.out.print(words[i]);
                if (i > 0) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}