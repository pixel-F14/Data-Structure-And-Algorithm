package Stack;

public class InfixToPostfix {

    /**
     * see the operator and return the precedence.
     * @param operator get char as operator.
     * @return return 2 for * , / and 1 for + , - . return -1 for other char.
     */
    static int precedence(char operator) {

        return switch (operator) {
            case '*', '/' -> 2;
            case '+', '-' -> 1;
            default -> -1;
        };
    }

    /**
     * get character and check for being operator.
     * @param c get char to check.
     * @return true if c was char.
     */
    static boolean isOperator(char c) {
        return "+-*/".indexOf(c) != -1;
    }

    /**
     * convert infix string to postfix.
     * @param infix get infix String.
     * @return return postfix string.
     */
    static String toPostfix(String infix) {

        if (infix == null || infix.isEmpty()) {
            throw new IllegalArgumentException("Expression can't be empty");
        }

        StringBuilder output = new StringBuilder();
        Stack<Character> stack = new Stack<Character>();

        for (int i = 0; i < infix.length(); i++) {

            char current = infix.charAt(i);

            if (Character.isLetterOrDigit(current)) {
                output.append(current);
            } else if (current == '(') {
                stack.push(current);
            } else if (current == ')') {

                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(stack.pop());
                }

                stack.pop();
            } else if (isOperator(current)) {

                while (!stack.isEmpty() &&
                        isOperator(stack.peek()) && (precedence(stack.peek()) >= precedence(current))) {

                    output.append(stack.pop());
                }

                stack.push(current);
            } else {
                throw new IllegalArgumentException("Invalid character: " + current);
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek() == '(') {
                throw new IllegalArgumentException("Invalid parentheses");
            }

            output.append(stack.pop());
        }

        return output.toString();
    }

    /**
     * get infix string convert int to postfix and then calculate the postfix string.
     * @param infix get string in infix and make it postfix.
     * @return return calculated integer number.
     *
     */
    static int calculate(String infix) {
        String postfix = toPostfix(infix);
        Stack<Integer> data = new Stack<Integer>();

        for (int i = 0; i < postfix.length(); i++) {

            if (!isOperator(postfix.charAt(i))) {
                data.push(Character.getNumericValue(postfix.charAt(i)));

            } else {
                int x = data.pop();
                int y = data.pop();
                switch (postfix.charAt(i)) {
                    case '+':
                        data.push(x+y);
                        break;
                    case '-':
                        data.push(y - x);
                        break;
                    case '*':
                        data.push(x * y);
                        break;
                    case '/':
                        data.push(y / x);
                        break;
                }
            }
        }

        return data.pop();
    }
}