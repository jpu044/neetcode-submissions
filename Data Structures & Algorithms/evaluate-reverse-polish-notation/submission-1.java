class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        int result = 0;
        List<String> operators = List.of("+", "-", "/", "*");
        for (String token : tokens) {
            switch (token) {
                case "+":
                    int a = stack.pop();
                    int b = stack.pop();

                    stack.push(b + a);
                    break;
                case "-":
                    int c = stack.pop();
                    int d = stack.pop();

                    stack.push(d - c);
                    break;
                case "/":
                    int p = stack.pop();
                    int q = stack.pop();

                    stack.push(q / p);
                    break;
                case "*":
                    int m = stack.pop();
                    int n = stack.pop();

                    stack.push(n * m);
                    break;
                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
