class Solution {
    public List<String> buildArray(int[] target, int n) {
        
        List<String> ans = new ArrayList<>();
        int i=0;

        for(int num=1; num<= n && i<target.length; num++){
            ans.add("Push");  // har number ko push kr denge

            if(num ==target[i]){   // agar number target se match kiya toh aage badh jayenge .. kyuki humse use pahle hi push kr diya hai 
                i++;
            }else{
                ans.add("Pop");   // target se nhi match karega toh pop
            }
        }
        return ans;
    }
}