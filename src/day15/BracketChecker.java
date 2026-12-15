package day15;

import java.util.ArrayDeque;
import java.util.Deque;

public class BracketChecker {

    public static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;               // закрывающая без открывающей
                }
                char open = stack.pop();
                if (!matches(open, c)) {
                    return false;               // неверная пара
                }
            }
        }
        return stack.isEmpty();                 // остались незакрытые?
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("{[()]}"));   // true
        System.out.println(isBalanced("([)]"));     // false
        System.out.println(isBalanced("(("));       // false
        System.out.println(isBalanced(")("));       // false
    }
}
