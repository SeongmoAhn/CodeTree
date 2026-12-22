import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Queue<Integer> q = new LinkedList<>();
        while (N-- > 0) {
            String command = sc.next();
            if (command.equals("push")) {
                int a = sc.nextInt();
                q.add(a);
            } else if (command.equals("pop")) {
                System.out.println(q.poll());
            } else if (command.equals("size")) {
                System.out.println(q.size());
            } else if (command.equals("empty")) {
                System.out.println(q.isEmpty() ? 1 : 0);
            } else {
                System.out.println(q.peek());
            }
        }
    }
}