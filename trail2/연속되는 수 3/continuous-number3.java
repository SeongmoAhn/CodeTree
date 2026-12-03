import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int prev = sc.nextInt();
        int cnt = 1, ans = 1;
        for (int i = 1; i < n; i++) {
            int a = sc.nextInt();
            cnt = (prev * a > 0) ? cnt + 1 : 1;
            prev = a;
            ans = Math.max(ans, cnt);
        }
        System.out.print(ans);
    }
}