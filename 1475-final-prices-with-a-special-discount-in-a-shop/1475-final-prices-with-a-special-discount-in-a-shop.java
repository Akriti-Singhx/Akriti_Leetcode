class Solution {
    public int[] finalPrices(int[] prices) {
        // hame discount krne k bad final price chahiye
        int n= prices.length;

        int[] ans= new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
        
        while(!stack.isEmpty() &&  // stack empty na ho 
        stack.peek() > prices[i]){    // top element i index wale element se bada ho
            stack.pop();
        }

        if(!stack.isEmpty()){   // stack empty nhi hai iska mtln top element current se chota hai isliye udse hum discount man lenge . 
            ans[i] = prices[i] - stack.peek();
        }else{
            ans[i] = prices[i];
        }
        stack.push(prices[i]);
        }
        return ans;
    }
}