import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int d1 = sc.nextInt();
        int m2 = sc.nextInt();
        int d2 = sc.nextInt();
        String A = sc.next();
        // Please write your code here.
        int day1 = D(m1, d1);
        int day2 = D(m2, d2);
        int diff = day2 - day1;
        int cnt = diff / 7;
        String[] arr = new String[]{"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int idx = 0;
        for (int i = 0; i < 7; i++) {
            if (arr[i].equals(A)) {
                idx = i;
                break;
            }
        }
        if (diff % 7 >= idx) cnt++;
        System.out.print(cnt);
    }
    public static int D(int m, int d) {
        int sum = 0;
        int[] num_of_days = new int[]{0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        for (int i = 1; i < m; i++) {
            sum += num_of_days[i];
        }
        return sum + d;
    }
}