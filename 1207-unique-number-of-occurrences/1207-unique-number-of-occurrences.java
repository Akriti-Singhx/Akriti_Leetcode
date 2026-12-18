class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        // isme hum har ek element ko map me put karnege 
        for(int num: arr){
            map.put(num, map.getOrDefault(num,0)+1);
        }

        HashSet<Integer> set  = new HashSet<>();

        // ab map ki values ko traverse karnege 
        for(int freq: map.values()){

            // agar duplicate vlue mila toh false
            if(set.contains(freq)){
                return false;
            }
            set.add(freq);
        }
        return true;
    }
}