class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<Integer>();
        int n = temperatures.length;
        int[] result = new int[n];
        for (int i = 0; i < temperatures.length; i++) {
            int temperature  = temperatures[i];
            if (i == 0) {
                stack.push(i);
                continue;
            }
            if(temperature > temperatures[stack.peek()]) {
                while(!stack.isEmpty() && temperatures[stack.peek()]<temperature) {
                    result[stack.peek()] = i-stack.pop();
                }
            }
            stack.push(i);
            
        }
        return result;
    }
}
