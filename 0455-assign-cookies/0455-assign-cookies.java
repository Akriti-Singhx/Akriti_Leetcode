class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int i=0; int j=0;
        while(i<g.length && j<s.length){
            // jiska greed 1 hoga use cookie milega , aur jiska 1 se zyada hoga use nhi miega aage badh jayenge
            if(s[j]>= g[i]){
                i++;
                j++;
            }else{
                j++;
            }
        }
        return i;

    }
}