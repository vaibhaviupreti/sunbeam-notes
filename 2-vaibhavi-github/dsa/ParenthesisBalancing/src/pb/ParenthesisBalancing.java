package pb;
import java.util.Scanner;
import java.util.Stack;

public class ParenthesisBalancing {

    // Function to check if parentheses are balanced
    public static boolean isBalanced(String expr) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            // Push opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }

            // For closing brackets
            else if (ch == ')' || ch == '}' || ch == ']') {

                // If stack is empty -> no opening bracket
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                // Check matching pairs
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        // If stack is empty → All brackets matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {

    	Scanner sc = new Scanner(System.in); 
    	System.out.println("enter a string: ");
        String str = sc.nextLine();   // Try changing this

        if (isBalanced(str))
            System.out.println("Balanced");
        else
            System.out.println("Not Balanced");
    }
}
