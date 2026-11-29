import java.util.*;
class Stu implements Comparable<Stu> {
    int i, h, w;
    public Stu(int i, int h, int w) {
        this.i = i; this.h = h; this.w = w;
    }

    @Override
    public int compareTo(Stu s) {
        if (this.h != s.h) return s.h - this.h;
        if (this.w != s.w) return s.w - this.w;
        return this.i - s.i;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Stu[] stus = new Stu[N];
        for (int i = 1; i <= N; i++) {
            stus[i - 1] = new Stu(i, sc.nextInt(), sc.nextInt());
        }
        Arrays.sort(stus);
        for (Stu s : stus) {
            System.out.printf("%d %d %d\n", s.h, s.w, s.i);
        }
    }
}