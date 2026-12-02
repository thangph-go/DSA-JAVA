package quay_lui;

import java.util.Scanner;

public class NQueen {
    static int N;
    static int[] result;
    static int count = 0;

    static boolean isSafe(int row, int col) {
        for(int i = 0; i < row; i++) {
            if(result[i] == col) {
                return false;
            }
            if(Math.abs(result[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    static void backtrack(int row) {
        if(row == N) {
            count++;
            System.out.println("Cách " + count + " :");
            for(int a = 0; a < N; a++) {
                for(int b = 0; b < N; b++) {
                    if(result[a] == b) {
                        System.out.print("Q ");
                    } else {
                        System.out.print(". ");
                    }
                }
                System.out.println();
            }
            System.out.println();
            return;
        }

        for(int col = 0; col < N; col++) {
            if(isSafe(row, col)) {
                result[row] = col;
                backtrack(row + 1);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        N = scanner.nextInt();
        result = new int[N];

        backtrack(0);
        System.out.println("Có " + count + " cách");
    }
}
