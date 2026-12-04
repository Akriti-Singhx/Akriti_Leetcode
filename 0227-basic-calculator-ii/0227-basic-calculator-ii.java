class Solution {
    public int calculate(String s) {
        // isme 4 type k operator aayenge jisko hamae alag alag manage krna hai
        // + -> num push , - -> -num push,  * -> pop top element and * with num , / -> pop top element and / with num

        Stack <Integer> stack = new Stack<>();

        int num=0;
        char operator = '+'; // first number ko positive treat krne k liye initially

        for(int i=0; i<s.length(); i++){
            char ch= s.charAt(i);

            // number k liye
            if(Character.isDigit(ch)){
                num = num *10 + (ch- '0');
            }

            if((!Character.isDigit(ch)  // current character digit nhi hai 
            && ch != ' ')   // curr character space nhi hai
            || i == s.length() -1){  // last character pr pahuch gaye hia

                if(operator == '+'){
                    stack.push(num);
                }
                else if(operator == '-'){
                    stack.push(-num);
                }

                else if(operator == '*'){
                    stack.push(stack.pop() * num);
                }
                else if(operator == '/'){
                    stack.push(stack.pop() / num);
                }
                operator = ch;  // curr operator save krta h.
                num=0;
            }
        }

        int result=0;
        while(!stack.isEmpty()){
            result += stack.pop();
        }
        return result;
    }
}

// agar / ya * hoga toh pahle ye num k sath perform hoga fir previous operator jo ki + ya - tha wo presult me calculate hoga . 