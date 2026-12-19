import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Character> list = new LinkedList<>();
        int N = sc.nextInt(), M = sc.nextInt();
        for (Character ch : sc.next().toCharArray()) {
            list.addLast(ch);
        }
        ListIterator<Character> iter = list.listIterator(list.size());
        while (M-- > 0) {
            String command = sc.next();
            if (command.equals("L")) {
                if (iter.hasPrevious()) iter.previous();
            } else if (command.equals("R")) {
                if (iter.hasNext()) iter.next();
            } else if (command.equals("D")) {
                if (iter.hasNext()) {
                    iter.next();
                    iter.remove();
                }
            } else {
                char ch = sc.next().charAt(0);
                iter.add(ch);
            }
        }
        for (char ch : list) {
            System.out.print(ch);
        }
    }
}