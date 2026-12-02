class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n= arr.length;

        int[] pse = new int[n];
        int[] nse= new int[n];

        Stack<Integer> st = new Stack<>();

        // for previous smaller element
        for(int i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }

            if(st.isEmpty()){
                pse[i] =-1;
            }else{
                pse[i] = st.peek();
            }
            st.push(i);
        }
        st.clear();

        // next smaller element

        for(int i=n-1; i>= 0; i--){
            while(!st.isEmpty()  && arr[st.peek()] > arr[i]){
                st.pop();
            }

            if(st.isEmpty()){
                nse[i]= n;
            }else{
                nse[i] = st.peek();
            }
            st.push(i);
        }

        // contribution
        long sum=0;
        int mod= 1000000007;

        for(int i=0; i<n; i++){
            long left = i-pse[i];
            long right = nse[i] - i;

            long contribution = (long) arr[i] * left * right;

            sum = (sum + contribution) % mod;
        }
        return (int) sum;
    }
}