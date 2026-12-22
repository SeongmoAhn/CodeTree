import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            list.add(i);
        }
        ListIterator<Integer> iter = list.listIterator();
        while (!list.isEmpty()) {
            int del = 0;
            for (int i = 0; i < k; i++) {
                if (iter.hasNext()) {
                    del = iter.next();
                } else {
                    iter = list.listIterator();
                    del = iter.next();
                }
            }
            iter.remove();
            System.out.print(del + " ");
        }
    }
}