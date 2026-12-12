class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        for (int i = 0; i < tokens.length; i++) {
           // System.out.print(stack);
            if (!stack.isEmpty() && tokens[i].equals("+")) {
                int x = stack.pop() + stack.pop();
                stack.push(x);

            } else if (!stack.isEmpty() && tokens[i].equals("*")) {
                int x = stack.pop() * stack.pop();
                stack.push(x);
            } else if (!stack.isEmpty() && tokens[i].equals("-")) {
                int x = stack.pop();
                int y = stack.pop();
                int z = y - x;
                stack.push(z);
            } else if (!stack.isEmpty() && tokens[i].equals("/")) {
                int x = stack.pop();
                int y = stack.pop();
                int z = y / x;
                stack.push(z);
            } else {
                stack.push(Integer.parseInt(tokens[i]));

            }
        }
        //System.out.print(stack.toString());
        return stack.pop();
    }
}
