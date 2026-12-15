class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> result = new ArrayList<>();

        // nums 1 ki freq ko hashmap me store karenge 
        for(int num: nums1){
            map.put(num, map.getOrDefault(num,0)+1);
        }

        // ab dusre array ko traverse karenge 
        for(int num: nums2){
            if(map.containsKey(num) && map.get(num) > 0){//  agar map me wo elemennt dubara mila aur uski freq 0 se zyada hui
                result.add(num); // toh usko result me add kr denge
                map.put(num, map.get(num)-1);  // aur freq ko kam kr denge
            }
        }

        int[] ans = new int[result.size()];

        for(int i=0; i<result.size(); i++){
            ans[i] = result.get(i);
        }
        return ans;
    }
}