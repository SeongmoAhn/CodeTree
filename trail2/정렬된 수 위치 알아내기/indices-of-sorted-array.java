import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        // Please write your code here.
        // (0, 4) (1, 1), (2, 5), (3, 3), (4, 6), (5, 7), (6, 2)
        // 3 0 4 2 5 6 1
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> arr[a] - arr[b]);
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) pos[idx[i]] = i + 1;
        for (int i : pos) {
            System.out.printf("%d ", i);
        }
    }
}