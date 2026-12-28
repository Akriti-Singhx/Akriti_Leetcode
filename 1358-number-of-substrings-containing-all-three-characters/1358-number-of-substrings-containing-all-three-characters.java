class Solution {
    public int numberOfSubstrings(String s) {
        // isme freq array banayenge jisme humm a,b,c k freq ko add krte jayenge 
        // aur agar a , b,c me ekoi bhi ek present nhi raha toh hum left++ kr denge aur freq kam kr denge 
        int[] freq = new int[3];
        int left=0;
        int count=0;

        for(int right=0; right<s.length() ; right++){

            freq[s.charAt(right)- 'a']++;

            while(freq[0]>0 && freq[1]>0 && freq[2]>0){
                count+= s.length() - right;
                freq[s.charAt(left) -'a']--;
                left++;
            }
        } 
        return count;
    }
}