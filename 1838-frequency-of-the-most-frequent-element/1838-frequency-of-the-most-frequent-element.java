class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        long sum=0;
        int maxFreq = 0;
        int left=0;

        for(int right=0; right<nums.length; right++){

            sum += nums[right];

            while ((long)(right - left + 1) * nums[right] - sum > k){ // jab tk k se badi hai total operations ki value tb tk l=sum me se left wle elemen ko kam karenge aur left ko aage badha k window shrink

            sum -= nums[left];
            left++;
            }
            maxFreq = Math.max(maxFreq , right-left+1);
        }
        return maxFreq;
    }
}