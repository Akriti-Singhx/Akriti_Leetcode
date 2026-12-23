class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        // edge case
        if(k<=1){
            return 0;
        }

        int left=0;
        int product= 1;
        int count=0;

        // jaise jaise aage badhenge waise product krte jayenge 
        for(int right=0; right< nums.length; right++){
            product *= nums[right];

            // agar product bada ho gya k se toh left se sabse pehla element ka product hata denge aur left se window kam kr denge
            while(product >= k){
                product /= nums[left];
                left++;
            }
            count += right-left+1;
        }
        return count;
    }
}