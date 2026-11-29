class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n= nums.length;

        int[] ans= new int[n];
        Arrays.fill(ans,-1);

        Stack<Integer> stack = new Stack<>();  // for storing index

        //  for circular traversal
        for(int i=2*n -1; i>=0; i--){

            int idx = i%n;  // ye isliye kyuki agar n se bade index ko traverse krna hoag toh wo modulud kr k n k under aa jayega

            // smaller and equal element remove krna 
            while(!stack.isEmpty() && 
            nums[stack.peek()] <= nums[idx]){ // current se chota ele mila
                stack.pop();
            }

            // dusra traversal -> 2, 1,0
            // jab current element se bada element hai 
            if(i<n){
                if(!stack.isEmpty()){
                    ans[idx] = nums[stack.peek()];  // ans me hum hum peek ele ko store karte h 
                }
            }
            stack.push(idx);     // stack me index push
        }
        return ans;
    }
}