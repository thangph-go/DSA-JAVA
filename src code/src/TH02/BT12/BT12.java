package TH02.BT12;

import java.util.ArrayList;
import java.util.Scanner;

public class BT12 {

    static ArrayList<Integer> current;

    static void backtrack(int remain, int maxValue) {

        if (remain == 0) {
            System.out.print("(");

            for (int i = 0; i < current.size(); i++) {
                System.out.print(current.get(i));

                if (i < current.size() - 1) {
                    System.out.print(" ");
                }
            }

            System.out.print(") ");
            return;
        }

        for (int i = Math.min(remain, maxValue); i >= 1; i--) {

            current.add(i);

            backtrack(remain - i, i);

            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {

            int n = sc.nextInt();

            current = new ArrayList<>();

            backtrack(n, n);

            System.out.println();
        }
    }
}
