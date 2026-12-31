class Solution {

    
    public int numberOfSubarrays(int[] nums, int k) {

        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public int atMost(int[] nums, int k) {
        
        int left=0;
        int oddCount=0;
        int count=0;

        for(int right=0; right<nums.length; right++){
            
            // oddCount badhega jab hame window me odd milega
            if(nums[right] %2 != 0){
                oddCount++;
            }

            // jab k se oddcount badhega tb hum window shrink karnege 
            while(oddCount >k){
                if(nums[left] %2 != 0){
                    oddCount--;
                }
                left++;
            }

            // har ek elemetn add krne k bad count hoga ki kitna subarray baega
            count+=right-left+1;
        }
        return count;
    }
}