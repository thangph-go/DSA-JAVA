package TH02.BT02;

import java.util.*;

class Activity {
    int start;
    int finish;

    Activity(int start, int finish) {
        this.start = start;
        this.finish = finish;
    }
}

public class BT02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int n = sc.nextInt();

            int[] start = new int[n];
            int[] finish = new int[n];

            for (int i = 0; i < n; i++) {
                start[i] = sc.nextInt();
            }

            for (int i = 0; i < n; i++) {
                finish[i] = sc.nextInt();
            }

            Activity[] arr = new Activity[n];

            for (int i = 0; i < n; i++) {
                arr[i] = new Activity(start[i], finish[i]);
            }

            Arrays.sort(arr,
                    (a, b) -> a.finish - b.finish);

            int count = 1;
            int lastFinish = arr[0].finish;

            for (int i = 1; i < n; i++) {
                if (arr[i].start >= lastFinish) {
                    count++;
                    lastFinish = arr[i].finish;
                }
            }

            System.out.println(count);
        }
    }
}
