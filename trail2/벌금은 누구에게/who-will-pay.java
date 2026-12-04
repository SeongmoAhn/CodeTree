import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(), M = sc.nextInt(), K = sc.nextInt();
        int[] cnt = new int[N + 1];
        while (M-- > 0) {
            int a = sc.nextInt();
            cnt[a]++;
            if (cnt[a] == K) {
                System.out.print(a);
                return ;
            }
        }
        System.out.print(-1);
    }
}