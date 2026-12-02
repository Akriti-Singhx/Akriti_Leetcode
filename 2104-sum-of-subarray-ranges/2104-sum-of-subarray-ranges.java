class Solution {
    public long subArrayRanges(int[] nums) {
        int n= nums.length;
        long sumMax = 0;
        long sumMin= 0;

        Stack<Integer> st = new Stack<>();

        // MAXIMUM CONTRIBUTION
        // Previous greater element

        int[] pge = new int[n];

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && nums[st.peek()] <= nums[i]){
                st.pop();
            }

            pge[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();

        // next greater element 
        int[] nge  = new int[n];

        for(int i=n-1; i>= 0; i--){
            while(!st.isEmpty() && nums[st.peek()] < nums[i]){  // current eement bada hai isliye pop ho jayega 
                st.pop();
            }

            nge[i] = st.isEmpty() ? n: st.peek();
            st.push(i);
        }

        // CALCULATING CONTRIBUTION FOR MAXIMUM SUM
        for(int i=0; i<n; i++){
            long left = i-pge[i];
            long right = nge[i] - i;

            sumMax += (long) nums[i] * left * right;
        }
        st.clear();

        // MINIMUM CONTRIBUTION 
        //previous smaller element 

        int[] pse = new int[n];

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
                st.pop();
            }

            pse[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        st.clear();

        // next smaller element
        int[] nse = new int[n];
        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && nums[st.peek()] > nums[i]){
                st.pop();
            }

            nse[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        // CALCULATING CONTRIBUTION FOR MINIMUM SUBARRAY SUM
        for( int i=0; i<n; i++){
            long left = i-pse[i];
            long right = nse[i]- i;

            sumMin += (long) nums[i] * left * right;
        }
        return sumMax - sumMin;
    }
}