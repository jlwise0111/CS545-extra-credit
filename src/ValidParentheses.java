import java.util.Stack;

public class ValidParentheses {
    public boolean isValid(String s) {


        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '[') {
                stack.push(s.charAt(i));
                continue;
            }

            if (!stack.isEmpty() && s.charAt(i) == ')' && stack.peek() == '(') {
                stack.pop();
            } else if (!stack.isEmpty() && s.charAt(i) == '}' && stack.peek() == '{') {
                stack.pop();
            } else if (!stack.isEmpty() && s.charAt(i) == ']' && stack.peek() == '[') {
                stack.pop();
            } else if (s.charAt(i) == ')' || s.charAt(i) == '}' || s.charAt(i) == ']') {
                return false;
            }
        }
        return stack.isEmpty();
    }
}
