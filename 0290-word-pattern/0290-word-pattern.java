class Solution {
    public boolean wordPattern(String pattern, String s) {
        // sabse pahle pattern k words ko split karenge
        String[] words = s.split(" ");

        if (pattern.length() != words.length) {
            return false;
        }

        // character aur uss character ki value store
        HashMap<Character, String> map = new HashMap<>();
        // duplicate na aaye isliye 
        HashSet<String> set = new HashSet<>();


        for (int i = 0; i < pattern.length(); i++) {
            // pattern ka string 
            char ch = pattern.charAt(i);
            // splitted word 
            String word = words[i];

            if (map.containsKey(ch)) {// agar map me wo character pahle se tha toh check karenge ki uski value khi alag toh nh . agar alag hui toh false

                if (!map.get(ch).equals(word)) {
                    return false;
                }

            } else {
                
                if (set.contains(word)) {
                    return false;
                }

                map.put(ch, word);
                set.add(word);
            }
        }

        return true;
    }
}