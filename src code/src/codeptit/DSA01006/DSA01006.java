package codeptit.DSA01006;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA01006 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while( T > 0) {
            int N = scanner.nextInt();
            int[] x = new int[N];
            for(int i = 0; i < N ; i++) {
                x[i] = i + 1;
            }

            List<String> arr = new ArrayList<>();

            while(true) {
                StringBuilder stringBuilder = new StringBuilder();
                for(int a = 0; a < N ; a++) {
                    stringBuilder.append(x[a]);
                }
                arr.add(stringBuilder.toString());

                int i = N - 2;
                while(i >= 0 && x[i] > x[i+1]) {
                    i--;
                }

                if(i < 0) {
                    break;
                }

                int j = N - 1;
                while(x[i] > x[j]) {
                    j--;
                }

                int temp = x[i];
                x[i] = x[j];
                x[j] = temp;

                int left = i + 1;
                int right = N - 1;
                while(left < right) {
                    temp = x[left];
                    x[left] = x[right];
                    x[right] = temp;
                    left++;
                    right--;
                }
            }

            for(int  i = arr.size() - 1; i >= 0; i--) {
                System.out.print(arr.get(i) + " ");
            }
            System.out.println();

            T--;
        }
    }
}
