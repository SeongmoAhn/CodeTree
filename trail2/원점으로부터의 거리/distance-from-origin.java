import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] points = new int[n][2];
        for (int i = 0; i < n; i++) {
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }
        // Please write your code here.
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> abs(points[a][0], points[a][1]) - abs(points[b][0], points[b][1]));
        for (Integer i : idx) {
            System.out.println(i + 1);
        }
    }
    public static int abs(int x, int y) {
        return Math.abs(x) + Math.abs(y);
    }
}