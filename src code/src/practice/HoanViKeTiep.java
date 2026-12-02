package practice;

import java.util.Scanner;

public class HoanViKeTiep {
    static int N;
    static int[] A;

    static void next() {

        int i = N-2;
        while(i >= 0 && A[i] > A[i+1]) {
            i--;
        }

        if(i < 0) return;

        int j = N - 1;
        while(A[j] < A[i]) {
            j--;
        }

        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;

        int right = N - 1;
        int left = i + 1;
        while(left < right) {
            temp = A[left];
            A[left] = A[right];
            A[right] = A[left];
            left++;
            right--;
        }

        for(int k = 0; k < N; k++) {
            System.out.print(A[k]);
        }
        System.out.println();

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T-- > 0) {
            N = scanner.nextInt();
            A = new int[N];
            for(int i = 0; i < N; i++) {
                A[i] = scanner.nextInt();
            }

            next();

        }
    }
}
