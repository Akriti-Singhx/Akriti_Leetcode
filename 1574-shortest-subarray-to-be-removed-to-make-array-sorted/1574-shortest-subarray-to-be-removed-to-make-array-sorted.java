class Solution {
    public int findLengthOfShortestSubarray(int[] arr) {
        int n= arr.length;
        int left=0;

        // finding sorted prefix
        while(left +1 <n && arr[left] <= arr[left+1]){
            left++;
        }
        if(left == n-1){
            return 0;
        }
        int right = n-1;
        while(right >0 && arr[right] >= arr[right-1]){
            right--;
        }

        //initially ya toh suffix rahega ya prefix . inme se jo chota hoga wo ans me store hoga aur ab iske aage prefix and suffix ko compare kr k 
        int ans= Math.min(n-left-1,right);
        int i=0;
        int j= right;

        // ab prefix aur suffix ko connect arenge
        // jaise jaise hum har ek prefix k element ko suffix k element se compare krte chalenge waise waise nikalne wala element kam hota jayega aur connected emenet badhte jaynge 
        while(i<= left && j<n){
            if(arr[i] <= arr[j]){
                ans= Math.min(ans, j-i-1);
                i++;
            }else{
                j++;
            }
        }
        return ans;
    }
}

// sabse pahle suffix me dekheng ki kaha tk sorted hai . fir prefix me dekhenge ki kaha tk sorted hai . agar aisa koi point aa gya jaha sorted nhi lag raha wahi ruk jayenge 
// [ 1,2,3,20,4,9,5,6,7]-> yaha 123 sorted h aur 567 sorted hai . toh hum 20,4,9 ko nikal denge kyuki ye wos subarray hai jo sorted nhi h
