class Solution {
    public int totalSteps(int[] nums) {
        //array ko non decreasing krne k liyeuska maximum time nikalna hai 
        //pahle sabhi elements ka time 0 hoga
        //fir jab jab hme bada element milega stack.peek se toh stack.peek wala element pop hogaa aur uska deletion time calculate hoga

        Stack<Integer> stack = new Stack<>();
        int[] dp = new int[nums.length];
        int ans=0;
        for(int i=0; i<nums.length; i++){
            int time=0;

            while(!stack.isEmpty() && nums[stack.peek()] <= nums[i]){
                time= Math.max(time, dp[stack.pop()]);
            }

            if(stack.isEmpty()){
                time=0;
            }else{
                time++;
            }

            dp[i] = time;
            ans= Math.max(ans, time);
            stack.push(i);
        } 
        return ans;
    }
}