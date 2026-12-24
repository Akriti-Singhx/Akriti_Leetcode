class Solution {
    public int numSubseq(int[] nums, int target) {
        int mod = 1_000_000_007;
        Arrays.sort(nums);

        // pow array me sare elements k power ko sore kr k rakhenge 
        int[] pow = new int[nums.length];
        pow[0] = 1;

        for(int i=1; i<nums.length; i++){
            pow[i] = (int)((pow[i-1]* 2L) %mod);
        }

        int left=0;
        int right= nums.length-1;
        int count=0;

        while(left <= right){
            if(nums[left] + nums[right] <= target){

                // agar isme pow[3] aaya toh pow[3] ki value pow array me store rahegi . waha se utha k hum yaha count me add kr sakte hai .
                count = (int)((count + (long)pow[right-left]) % mod);
                left++;
            }else{
                right--;
            }
        }
        return count;
    }
}