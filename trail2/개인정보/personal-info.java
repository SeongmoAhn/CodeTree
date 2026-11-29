import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 5;
        String[] names = new String[n];
        int[] heights = new int[n];
        double[] weights = new double[n];
        for (int i = 0; i < n; i++) {
            names[i] = sc.next();
            heights[i] = sc.nextInt();
            weights[i] = sc.nextDouble();
        }
        // Please write your code here.
        Integer[] idx = new Integer[n];
        System.out.println("name");
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> names[a].compareTo(names[b]));
        for (int i : idx) {
            System.out.printf("%s %d %.1f\n", names[i], heights[i], weights[i]);
        }
        
        System.out.println();
        System.out.println("height");
        Arrays.sort(idx, (a, b) -> heights[b] - heights[a]);
        for (int i : idx) {
            System.out.printf("%s %d %.1f\n", names[i], heights[i], weights[i]);
        }
    }
}