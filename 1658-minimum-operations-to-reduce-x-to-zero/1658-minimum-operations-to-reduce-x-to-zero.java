class Solution {
    public int minOperations(int[] nums, int x) {
        // Hume aisa subarray chahiye jiska sum = totalSum - x ho.
        // Kyunki totalSum me se is subarray ka sum minus karne par x bachega.
        // Matlab: totalSum - target = x
        // Isliye target = totalSum - x.

        int totalSum=0;

        for(int num: nums){
            totalSum += num;
        }

        int target = totalSum -x;

        if(target < 0){
            return -1;
        }

        if(target == 0){
            return nums.length;
        }

        int sum=0;
        int left=0;
        int maxLengthSubarray = -1;

        for(int right=0 ; right <nums.length ; right++){
            sum += nums[right];

            while(left <= right && sum>target){
                sum -= nums[left];
                left++;
            }
            if(sum == target){
                maxLengthSubarray = Math.max(maxLengthSubarray, right-left+1);
            }
        }

        if(maxLengthSubarray == -1){
            return -1;
        }
        return nums.length - maxLengthSubarray;
    }
}