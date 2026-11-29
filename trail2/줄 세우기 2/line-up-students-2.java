import java.util.*;
class Student implements Comparable<Student> {
    int h, w, i;
    public Student(int h, int w, int i) {
        this.h = h; this.w = w; this.i = i;
    }
    @Override
    public int compareTo(Student s) {
        if (this.h != s.h) return this.h - s.h;
        return s.w - this.w;
    }
}
public class Main {
    public static final int MAX_N = 1000;

    public static int[] h = new int[MAX_N];
    public static int[] w = new int[MAX_N];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            h[i] = sc.nextInt();
            w[i] = sc.nextInt();
        }
        // Please write your code here.
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            students[i] = new Student(h[i], w[i], i + 1);
        }
        Arrays.sort(students);
        for (Student s : students) {
            System.out.printf("%d %d %d\n", s.h, s.w, s.i);
        }
    }
}
