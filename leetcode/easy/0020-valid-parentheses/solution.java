import java.util.Stack;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }

                char opening = stack.pop();

                if (ch == ')' && opening != '(') return false;
                if (ch == ']' && opening != '[') return false;
                if (ch == '}' && opening != '{') return false;
            }
        }

        // Any leftover opening bracket means the string is invalid.
        return stack.isEmpty();
    }
}