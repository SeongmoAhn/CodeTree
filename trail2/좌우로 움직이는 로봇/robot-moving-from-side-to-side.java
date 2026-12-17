import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), M = sc.nextInt();

        int[] a = new int[2000001];
        int[] b = new int[2000001];

        int timeA = move(sc, a, N);
        int timeB = move(sc, b, M);

        int count = 0;

        for (int i = 1; i <= Math.max(timeA, timeB); i++) {
            if (a[Math.min(i - 1, timeA)] != b[Math.min(i - 1, timeB)]
                && a[Math.min(i, timeA)] == b[Math.min(i, timeB)]) {
                count++;
            }
        }

        System.out.println(count);
    }

    private static int move(Scanner sc, int[] pos, int n) {
        int time = 0;

        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();
            char direct = sc.next().charAt(0);

            for (int j = 0; j < t; j++) {
                pos[time + 1] = pos[time] + (direct == 'R' ? 1 : -1);
                time++;
            }
        }

        return time;
    }
}