class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {

     int n= words.length;
    int[] prefix = new int[n];
    int count=0;

    // isme har word ke first an last wale element ko check karenge ki wo vowel hai toh count badh jayega aur prefix me wo count add ho jayega

    for(int i=0; i<n; i++){
        String word = words[i];
        char first = word.charAt(0);
        char last= word.charAt(word.length() - 1);

        if(isVowel(first) && isVowel(last)){
            count++;
        }
        prefix[i] = count;
    }   

    int[] ans = new int[queries.length];
    for (int q = 0; q < queries.length; q++) {

            int l = queries[q][0];
            int r = queries[q][1];

            if (l == 0) {
                ans[q] = prefix[r];
            } else {
                ans[q] = prefix[r] - prefix[l - 1];
            }
        }

        return ans;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i'
            || c == 'o' || c == 'u';
    }
}