import java.util.Scanner;
public class Main {
    private static String adjustmentHashOf(String request, String employeeNumber) {
        return String.join("|", "ADJUSTMENT",
                request, employeeNumber);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        // Please write your code here.
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j + 2 < n; j++) {
                int cnt = grid[i][j] + grid[i][j + 1] + grid[i][j + 2];
                ans = Math.max(ans, cnt);
            }
        }
        System.out.print(ans);
    }
}