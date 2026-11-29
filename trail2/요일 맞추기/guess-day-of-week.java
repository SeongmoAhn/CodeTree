import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int d1 = sc.nextInt();
        int m2 = sc.nextInt();
        int d2 = sc.nextInt();
        // Please write your code here.
        int days = (getDays(m2, d2) - getDays(m1, d1)) % 7;
        
        String[] what = new String[]{"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        if (days < 0) days = 7 + days;
        System.out.print(what[days]);
    }
    public static int getDays(int d, int m) {
        int[] num_of_days = new int[]{0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int sum = 0;
        for (int i = 1; i < d; i++) {
            sum += num_of_days[i];
        }
        return sum + m;
    }
}