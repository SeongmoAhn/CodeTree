import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        int N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            String command = sc.next();
            if (command.equals("push_back")) {
                arr.add(sc.nextInt());
            } else if (command.equals("pop_back")) {
                arr.remove(arr.size() - 1);
            } else if (command.equals("size")) {
                System.out.println(arr.size());
            } else {
                System.out.println(arr.get(sc.nextInt() - 1));
            }
        }
    }
}