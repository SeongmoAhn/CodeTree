import java.util.*;
class P implements Comparable<P> {
    String n;
    int h, w;
    public P(String n, int h, int w) {
        this.n = n; this.h = h; this.w = w;
    }

    @Override
    public int compareTo(P p) {
        if (this.h != p.h) return this.h - p.h;
        return p.w - this.w;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] name = new String[n];
        int[] height = new int[n];
        int[] weight = new int[n];
        for (int i = 0; i < n; i++) {
            name[i] = sc.next();
            height[i] = sc.nextInt();
            weight[i] = sc.nextInt();
        }

        // Please write your code here.
        P[] ps = new P[n];
        for (int i = 0; i < n; i++) {
            ps[i] = new P(name[i], height[i], weight[i]);
        }
        Arrays.sort(ps);
        for (P p : ps) {
            System.out.printf("%s %d %d\n", p.n, p.h, p.w);
        }
    }
}
