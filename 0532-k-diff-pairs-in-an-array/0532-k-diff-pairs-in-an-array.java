class Solution {
    public int findPairs(int[] nums, int k) {
        if(k<0){
            return 0;
        }

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> pairs = new HashSet<>();

        for(int num: nums){
            if(seen.contains(num-k)){  // b-a = k -> k+a= b
                pairs.add(num);
            }
            if(seen.contains(num+k)){
                pairs.add(num+k);
            }
            seen.add(num);
        }

        return pairs.size();
    }
}