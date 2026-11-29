class Solution {
    public boolean canBeValid(String s, String locked) {
        int n=s.length();

        // opening and closing bracket ka pair odd nhi hona chahiye
        if(n%2 != 0){
            return false;
        }

        // first pass from left to right
        int open=0;
        for(int i=0; i<n; i++){
            if(locked.charAt(i) == '0' ||         // unlock hai 
             s.charAt(i) == '(' ){            // opening bracket mila
                open++;
            }else{
                open--;
            }

            // agar closing bracket extra hai 
            if(open<0){
                return false;
            }
        }

        // for second pass from right to left
        int close=0;
        for(int i=n-1; i>0; i--){
            if(locked.charAt(i) == '0' ||    // unlock hai 
            s.charAt(i) == ')'){         // closing bracket mila
                close++;
            }else{
                close--;
            }

            // agar opening bracket zyada hai
            if(close<0){
                return false;
            }
        }

        return true;
    }
}