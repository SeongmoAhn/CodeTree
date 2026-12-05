import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] dy = new int[]{-1, 0, 0, 1};
        int[] dx = new int[]{0, -1, 1, 0};
        int N = sc.nextInt();
        int y = 0, x = 0;
        while (N-- > 0) {
            char d = sc.next().charAt(0);
            int n = sc.nextInt();
            int idx = 0;
            if (d == 'W') idx = 0;
            else if (d == 'S') idx = 1;
            else if (d == 'N') idx = 2;
            else idx = 3;
            y += dy[idx] * n;
            x += dx[idx] * n;
        }
        System.out.printf("%d %d", y, x);
    }
}