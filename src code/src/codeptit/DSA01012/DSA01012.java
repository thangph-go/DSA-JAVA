package codeptit.DSA01012;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA01012 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int T = scanner.nextInt();
        while(T > 0) {
            int N = scanner.nextInt();
            List<String> gray = new ArrayList<>();
            gray.add("0");
            gray.add("1");

            for(int len = 2; len <= N; len++) {
                List<String> newGray = new ArrayList<>();

                for(int i = 0; i < gray.size(); i++) {
                    newGray.add("0" + gray.get(i));
                }
                for(int j = gray.size() - 1; j >= 0; j--) {
                    newGray.add("1" + gray.get(j));
                }

                gray = newGray;
            }

            for(int k = 0; k < gray.size(); k++) {
                System.out.print(gray.get(k) + " ");
            }
            System.out.println();

            T--;
        }
    }
}
