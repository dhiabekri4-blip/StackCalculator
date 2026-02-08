import java.util.Scanner;
import java.util.Stack;

public class Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Stack Calculator!");
        System.out.print("Enter an expression (example: 12 + 34 * 2): ");
        String input = sc.nextLine().replaceAll("\\s+", ""); // remove spaces

        String postfix = infixToPostfix(input);
        int result = evaluatePostfix(postfix);
        System.out.println("Result: " + result);
    }

    public static int evaluatePostfix(String postfix) {
        Stack<Integer> stack = new Stack<>();
        String number = ""; // for multi-digit numbers

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);

            if (Character.isDigit(c)) {
                number += c; // build the number
            } else if (c == ' ') {
                if (!number.isEmpty()) {
                    stack.push(Integer.parseInt(number));
                    number = "";
                }
            } else { // operator
                if (!number.isEmpty()) {
                    stack.push(Integer.parseInt(number));
                    number = "";
                }
                int b = stack.pop();
                int a = stack.pop();
                switch (c) {
                    case '+':
                        stack.push(a + b);
                        break;
                    case '-':
                        stack.push(a - b);
                        break;
                    case '*':
                        stack.push(a * b);
                        break;
                    case '/':
                        stack.push(a / b);
                        break;
                }
            }
        }

        // push last number if exists
        if (!number.isEmpty()) {
            stack.push(Integer.parseInt(number));
        }

        return stack.pop();
    }

    public static String infixToPostfix(String infix) {
        String result = "";
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (Character.isDigit(c)) {
                while (i < infix.length() && Character.isDigit(infix.charAt(i))) {
                    result += infix.charAt(i);
                    i++;
                }
                result += " "; // separate numbers
                i--; // adjust index
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                while (!stack.isEmpty() && precedence(c) <= precedence(stack.peek())) {
                    result += stack.pop() + " ";
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            result += stack.pop() + " ";
        }

        return result.trim();
    }

    public static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }
}