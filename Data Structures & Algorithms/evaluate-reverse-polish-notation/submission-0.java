class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;

        for (int i = 0; i < tokens.length; i++) {
            if (!stack.isEmpty() && tokens[i].equals("-")) {
                int x = stack.pop();
                int y = stack.pop();

                stack.push(y - x);
            } else if (!stack.isEmpty() && tokens[i].equals("+")) {
                int x = stack.pop() + stack.pop();
                stack.push(x);
            } else if (!stack.isEmpty() && tokens[i].equals("*")) {
                int x = stack.pop() * stack.pop();
                stack.push(x);
            } else if (!stack.isEmpty() && tokens[i].equals("/")) {
                int x = stack.pop();
                int y = stack.pop();

                stack.push(y / x);
            } else {

                int x = Integer.parseInt(tokens[i]);

                stack.push(x);
            }
        }

        return stack.peek();
    }
}