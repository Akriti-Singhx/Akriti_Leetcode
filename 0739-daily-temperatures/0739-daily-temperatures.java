class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] ans =new int[n];

        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<n; i++){

            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]){
                int idx = stack.pop();
                ans[idx] = i-idx;  // curr index se pichle index ko minus karenge tb days aa jayega 
            }
            stack.push(i);   // stack me index push 
            // ans array me temperature push( index ka value)
        }
        return ans;
    }
}