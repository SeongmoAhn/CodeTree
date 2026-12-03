import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int prev = sc.nextInt();
        int cnt = 1, ans = 1;
        for (int i = 1; i < n; i++) {
            int cur = sc.nextInt();
            cnt = (prev < cur) ? cnt + 1 : 1;
            ans = Math.max(ans, cnt);
            prev = cur;
        }
        System.out.print(ans);
    }
}