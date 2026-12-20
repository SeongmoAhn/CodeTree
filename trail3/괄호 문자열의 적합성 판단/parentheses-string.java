import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        // Please write your code here.
        int s = 0;
        for (char ch : str.toCharArray()) {
            if (ch == '(') {
                s++;
            } else {
                if (s > 0) {
                    s--;
                } else {
                    System.out.print("No");
                    return ;
                }
            }
        }
        if (s > 0) System.out.print("No");
        else System.out.print("Yes");
    }
}