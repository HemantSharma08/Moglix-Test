
import java.util.Scanner;
import java.util.Stack;

public class LongestValidParentheses {

    // Problem: Find the length of the longest valid parentheses substring.


    // Brute Force Approach Code
    // Time Complexity: O(n^3)
    // Space Complexity: O(n)

    static int bruteForce(String s) {
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 2; j <= s.length(); j += 2) {
                String str = s.substring(i, j);
                if (checkValid(str)) {
                    max = Math.max(max, str.length());
                }
            }
        }
        return max;
    }

    // Checks whether the given parentheses substring is valid
    static boolean checkValid(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                count++;
            } else {
                count--;
            }
            // Invalid if closing brackets exceed opening brackets
            if (count < 0) {
                return false;
            }
        }
        return count == 0;
    }


    // Optimized Approach Code using Stack
    // Time Complexity: O(n)
    // Space Complexity: O(n)

    static int optimized(String s) {
        Stack<Integer> st = new Stack<>();

        // Base index to calculate valid substring length
        st.push(-1);
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                st.push(i);
            } else {
                st.pop();
                if (st.isEmpty()) {
                    // Current closing bracket is unmatched
                    st.push(i);
                } else {
                    // Calculate current valid substring length
                    int len = i - st.peek();
                    max = Math.max(max, len);
                }
            }
        }
        return max;
    }


    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter string: ");
            String s = sc.nextLine();
            // int ans = bruteForce(s);
            int ans = optimized(s);
            System.out.println("Optimized Output: " + ans);
        }
    }
}
