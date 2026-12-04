import java.util.*;
public class Main {
    static final int SIZE = 1_000_001;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), M = sc.nextInt();
        int[] pos1 = new int[SIZE], pos2 = new int[SIZE];
        int time = 1;
        while (N-- > 0) {
            int v = sc.nextInt(), t = sc.nextInt();
            while (t-- > 0) {
                pos1[time] = pos1[time - 1] + v;
                time++;
            }
        }
        time = 1;
        while (M-- > 0) {
            int v = sc.nextInt(), t = sc.nextInt();
            while (t-- > 0) {
                pos2[time] = pos2[time - 1] + v;
                time++;
            }
        }
        int cnt = 0, leader = 0; // 0: 동점, 1: A 선두, 2: B 선두
        for (int i = 1; i < time; i++) {
            if (pos1[i] > pos2[i]) {
                if (leader == 2) cnt++;
                leader = 1;
            } else if (pos2[i] > pos1[i]) {
                if (leader == 1) cnt++;
                leader = 2;
            }
        }
        System.out.print(cnt);
    }
}