class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int left=0;
        long sum=0;
        long maxSum=0;

        for(int right = 0; right<nums.length; right++){
            // adding the incoming element in sum
            sum += nums[right];
            // adding the emenet and its freq in map
            map.put(nums[right], map.getOrDefault(nums[right],0) + 1);

            //agar window size badi ho gayi toh uss ement k sum ko window se nikal ddenge aur map se uski ek freq ko kam kr denge 
            if(right - left +1 > k){
                sum -= nums[left];
                map.put(nums[left], map.get(nums[left])-1);

                // remove krne k bad agar kisi element ki freq 0 ho gayi toh use map se bhi remove kr denge 
                if(map.get(nums[left]) == 0){
                    map.remove(nums[left]);
                }
                left++;
            }

            if(right - left +1 ==k && map.size() == k){
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }
}