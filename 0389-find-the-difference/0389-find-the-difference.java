class Solution {
    public char findTheDifference(String s, String t) {
        HashMap<Character,Integer> map = new HashMap<>();
        // counting the character of s
        for(char ch: s.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0) + 1);
        }
         // checking if t has the same character as of s and if any character does not matches . then return the same character.
        for(char ch : t.toCharArray()){
            if(!map.containsKey(ch)){
                return ch;
            }
            map.put(ch, map.get(ch) -1);  // jab t me character mila toh frequescy ko decrease kr denge 

        if(map.get(ch) == 0){
            map.remove(ch);
        }
        }
        return ' ';
    }
}