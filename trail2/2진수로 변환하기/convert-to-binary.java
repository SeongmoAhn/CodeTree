import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        String str = "";
        while (n != 0) {
            str += String.valueOf(n % 2);
            n /= 2;
        }
        if (str.length() == 0) {
            System.out.print(0);
            return ;
        }
        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
        }
    }
}