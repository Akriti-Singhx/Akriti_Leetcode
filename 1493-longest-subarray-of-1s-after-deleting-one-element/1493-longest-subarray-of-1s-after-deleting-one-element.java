class Solution {
    public int longestSubarray(int[] nums) {
        
        int left=0;
        int zeroCount=0;
        int maxLength=0;

        for(int right=0; right<nums.length; right++){

            // zero milega toh count increase higa 
            if(nums[right] == 0){
                zeroCount++;
            }

            // agar 2 zero ho gaye toh window shrink karnege 
            while(zeroCount > 1){
                if(nums[left] == 0){
                    zeroCount--;
                }
                left++;
            }
            maxLength = Math.max(maxLength, right-left);
        }
        return maxLength;
    }
}