package lab3;
import java.util.*;
public class Q4 {
    public String removeDuplicates(String s) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!st.isEmpty() && st.peek() == ch) {
                st.pop();
            }
            else {
                st.push(ch);
            }
        }

        String ans = "";

        for (char ch : st) {
            ans += ch;
        }

        return ans;
    }
}
