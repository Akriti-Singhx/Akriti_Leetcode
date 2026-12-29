class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        
        // freq array jo T aur F ki freq store karega
        int[] freq = new int[2];

        int left=0;
        int maxLength=0;

        for(int right =0; right< answerKey.length() ; right++){

            // character kon sa hai use index me store kiya  
            int index = answerKey.charAt(right) == 'T'?0:1;  // if it is T then index 0 will ++ , if it is F then index 1 will ++
              // ab current index ki freq ko array me badhayenge
            freq[index]++;

            // ab agar window invlid ai toh shrink karenge 
            // ab T and F me se jo min freq hogi use k se kam ya equal hona chahiye 

            while(Math.min(freq[0],freq[1]) > k){

                int leftIndex = answerKey.charAt(left) == 'T'? 0:1;
                freq[leftIndex]-- ;  // freq kam kr diya agar min freq k se badi h

                left++;  // window shrink
            }
            maxLength = Math.max(maxLength, right-left +  1);
        }
        return maxLength;
    }
}