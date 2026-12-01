class Solution {
    public List<String> buildArray(int[] target, int n) {
        // sabse pahle ahr number ko push karnege , fir ek ek ko check karenge ki wo target se match karega ya nhi . agar match hua toh push warna pop

        List<String> operations = new ArrayList<>();
        int j=0;

        for(int i=1; i<=n; i++){
            operations.add("Push");

            if(i == target[j]){
                j++;
            }
            else{
                operations.add("Pop");
            }

            if(j == target.length){
                break;
            }
        }
        return operations;
    }
}