class Solution {
    public String decodeString(String s) {
        // sabse pahle dono variable aur dono stack ko initialize
        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();

        int currentNum=0;
        StringBuilder currentString = new StringBuilder();

        for(char ch: s.toCharArray()){

            // agar character me number aaya
            if(Character.isDigit(ch)){
                currentNum= currentNum * 10 +(ch-'0');
            }

            // [ aaya toh countStack aur stringStack ko update karenge fir baki dono variables reset taki agle element me mix na ho 
            else if(ch == '['){
                countStack.push(currentNum);
                stringStack.push(currentString);

                currentNum=0;
                currentString = new StringBuilder();
            } 

            // agar ] aaya toh loop chalega repeat ka 
            else if(ch == ']'){
                int repeat = countStack.pop();
                StringBuilder prevEle = stringStack.pop();

                for(int i=0; i<repeat; i++){
                    prevEle.append(currentString);
                }

                // prev ele ko hum current string bana denge aur fir loop uspe chalega agar fir ] aaya toh 
                currentString = prevEle;
            }
            else{
                currentString.append(ch);
            }
        }
        return currentString.toString();
    }
}