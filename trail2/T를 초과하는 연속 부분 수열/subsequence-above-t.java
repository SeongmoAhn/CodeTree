import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), T = sc.nextInt();
        int cnt = 0, ans = 0;
        for (int i = 0; i < N; i++) {
            int cur = sc.nextInt();
            cnt = (cur > T) ? cnt + 1 : 0;
            ans = Math.max(ans, cnt);
        }
        System.out.print(ans);
    }
}