import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] cnt = new int[202];
        for (int i = 0; i < n; i++) {
            int a = sc.nextInt() + 100;
            int b = sc.nextInt() + 100;
            for (int j = a; j <= b; j++) {
                cnt[j]++;
            }
        }
        int M = -1;
        for (int i = 0; i < 202; i++) {
            if (cnt[i] > M) M = cnt[i];
        }
        System.out.print(M);
    }
}