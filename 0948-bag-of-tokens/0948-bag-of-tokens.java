class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int left = 0;
        int right= tokens.length-1;

        int score =0;
        int maxScore=0;

        
        while(left <= right){

            // if power is smaller than the ith power then subtract it and get the score
            if(power>= tokens[left]){
                power -= tokens[left];
                score++;
                left++;
                maxScore = Math.max(maxScore, score);

                // if we have score greater than 0 than we are able to count more poe and loose score rather than loosing the power  
            }else if(score>0){
                power += tokens[right];
                score--;
                right--;

            }else{
                break;
            }
        }
        return maxScore;
    }
}

//// hame maximum score chahiye . aur hamare pas do operation hai ki hum token kkam kr k score badha sakte hai aur token ko badha kr k score ko kam kr sakte hai . toh isme hum greedy method ka use kr sakte hai jisme agar hame score kam hi krna hai toh kyu na hum isme apna bhala soch k bade wale token ko badha de aur agar score badhana hai toh kam wale token ko minus kr de taki hamara zyada loss bhi na ho  