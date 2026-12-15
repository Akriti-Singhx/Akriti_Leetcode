class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();

        // agar set me wo number dubara aa gya mtlb cycle detect ho gayi 
        while(n != 1){
            if(set.contains(n)){
                return false;
            }
            // agar duplicate number nhi aaya toh uss number ko set me add kr denge 
            set.add(n);

            // ab har ek digit ka square kr k usko dusre wale digit k square me add karenge 
            int sum=0;
            while(n>0){
                int digit= n%10;
                sum += digit*digit;
                n= n/10;
            }
            n=sum;
        }
        return true;
    }
}