class Solution {
    public int maxWidthRamp(int[] nums) {
        // sabse pahle hame jaise jaise choti value milti jayegi waise waise hum element ko stack me push krte jayenge
        Stack<Integer> stack = new Stack<>();
        for(int i=0; i<nums.length; i++){
            if(stack.isEmpty()  || nums[i] < nums[stack.peek()]){
                stack.push(i);
            }
        }

        // ab right to left traverse kr k hum maximum width find karnege 
        // right to left isliyekr rahr kyuki max width find krne k liye right wale index ki value pahle hi badi mil sakti hai 
        
        int maxWidth=0;
        for(int j=nums.length-1; j>=0;j--){
            while(!stack.isEmpty() && nums[j] >=nums[stack.peek()]){
                int i= stack.pop();

                maxWidth = Math.max(maxWidth, j-i);
            }
        }
        return maxWidth;
    }
}