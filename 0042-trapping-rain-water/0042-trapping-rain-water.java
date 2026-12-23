class Solution {
    public int trap(int[] height) {
        int left=0;
        int right= height.length-1;

        int leftMax=0;
        int rightMax=0;

        int water = 0;


        while(left<right){

            //agar left height right height se badi hai 
            if(height[left] <= height[right]){

                // agar current height badi hai left ki maximm height se 
                if(height[left] >leftMax){
                    leftMax = height[left];
                }else{
                    water += leftMax - height[left];
                }
                left++;
            }
            else{
                if(height[right] > rightMax){
                    rightMax = height[right];
                }else{
                    water += rightMax- height[right];
                }
                right--;
            }
        }
        return water;
        
    }
}

// isme hame ye krna hai ki kitna pani store ho sakta hai do buildings k bich . toh jo building choti hogi utn ahi pani store ho payega aur current building ka height b/hoga to uss height ko minimum height wali building se minus kar denge jise pata chal jayega ki kitna store hoga