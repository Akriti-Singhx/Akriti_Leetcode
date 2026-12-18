class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // pahle do arrays ka sum nikalenge aur uske ans ki freq ko map me store
        for(int a: nums1){
            for(int b: nums2){
                int sum1= a+b;
                map.put(sum1, map.getOrDefault(sum1, 0)+1);
            }
        }

        int count=0;
        // ab nums3 aur nums4 ka sum check karenge 
        for(int c: nums3){
            for(int d: nums4){
                int sum2= -(c+d);
                // agar map me pahle se iske ans se matching ans hoga with freq toh count me freq ko add kr denge
                if(map.containsKey(sum2)){
                    count+= map.get(sum2);
                }
            }
        }
        return count;
    }
}

// sum1 + -(sum2)
//a+b = -(c+d)