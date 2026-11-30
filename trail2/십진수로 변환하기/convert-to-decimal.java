import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] arr = sc.next().toCharArray();
        // Please write your code here.
        int num = 0;
        for (char ch : arr) {
            num = num * 2 + (int) (ch - '0');
        }
        System.out.print(num);
    }
}