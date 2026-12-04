import java.util.*;

public class Main {
    static final int SIZE = 1_000_001;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), M = sc.nextInt();
        int[] pos1 = new int[SIZE], pos2 = new int[SIZE];
        int t = 1;
        for (int i = 0; i < N; i++) {
            char d = sc.next().charAt(0);
            int steps = sc.nextInt();
            for (int j = 0; j < steps; j++) {
                pos1[t] = pos1[t - 1] + (d == 'R' ? 1 : -1);
                t++;
            }
        }
        t = 1;
        for (int i = 0; i < M; i++) {
            char d = sc.next().charAt(0);
            int steps = sc.nextInt();
            for (int j = 0; j < steps; j++) {
                pos2[t] = pos2[t - 1] + (d == 'R' ? 1 : -1);
                t++;
            }
        }
        for (int i = 1; i < t; i++) {
            if (pos1[i] == pos2[i]) {
                System.out.print(i);
                return;
            }
        }
        System.out.print(-1);
    }
}