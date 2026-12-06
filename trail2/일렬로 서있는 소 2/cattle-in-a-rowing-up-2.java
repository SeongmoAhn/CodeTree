import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        // Please write your code here.
        int cnt = 0;
        for (int i = 0; i + 2 < n; i++) {
            int one = arr[i];

            for (int j = i + 1; j + 1 < n; j++) {
                int two = arr[j];
                if (one > two) continue;

                for (int k = j + 1; k < n; k++) {
                    int three = arr[k];
                    if (two > three) continue;

                    cnt++;
                }
            }
        }
        System.out.print(cnt);
    }
}