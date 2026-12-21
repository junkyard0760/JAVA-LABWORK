package lab3;
import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        char[] stack = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {
            top++;
            stack[top] = s.charAt(i);
        }

        while (top != -1) {
            System.out.print(stack[top]);
            top--;
        }

        sc.close();
    }
}
