class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        // har ek character ko traverse kr k usko map me add karenge 
        for(char ch: s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        int length=0;

        // agar even hua toh direct length me add krte jayenge aur agar oddd hu atoh jo tottal length hogi usme se 1 minus kar denge ababa - middle a ko htao
        for(int count: map.values()){
            if(count % 2 == 0){
                length += count;
            }else{
                length += count-1;
            }
        }

        // ab agar length abhi bhi chota hai original length se iska mtln string odd thi 
        if(length < s.length()){
            length++;
        }
        return length;
    }
}