class Solution {
    public int maximumBeauty(int[] nums, int k) {
        Arrays.sort(nums);

        int left=0;
        int maxBeauty = 0;

        for(int right=0; right<nums.length; right++){

            // formula for total operations that can be performed
            while(nums[right] - nums[left] > 2*k){  // agar window valid nhi hai toh shrink kr denge 
                left++;
            }
            maxBeauty = Math.max(maxBeauty,right-left+1);
        }
        return maxBeauty;
    }
}