package practice;

import java.util.Scanner;

public class HoanViCuaN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int[] A = new int[N];
        for(int i = 0; i < N; i++) {
            A[i] = i+1;
        }

        while(true) {
            for(int i = 0; i < N; i++) {
                System.out.print(A[i]);
            }
            System.out.println();

            int i = N - 2;
            while(i >= 0 && A[i] > A[i+1]) {
                i--;
            }

            if(i < 0) break;

            int j = N - 1;
            while(j >= 0 && A[j] < A[i]) {
                j--;
            }

            int temp = A[i];
            A[i] = A[j];
            A[j] = temp;

            int left = i + 1;
            int right = N - 1;
            while(left < right) {
                temp = A[left];
                A[left] = A[right];
                A[right] = temp;
                left++;
                right--;
            }

        }
    }
}
