class Solution {
    public int evalRPN(String[] tokens) {
        // isme hum number ko stack me push karnege , agar koi operator aaya toh stack me se 2 numbers ko pop kr k unpe operation perform karnege fir resultko stack me daal denge

        Stack<Integer> stack = new Stack<>();
        for(String token: tokens){
            
            // agar operator aaya 
            if(token.equals("+") || token.equals("-") || token.equals("/") ||
            token.equals("*")){

                int b =stack.pop();
                int a = stack.pop();

                int result= 0;

                if(token.equals("+")){
                    result = a+b; 
                }
                else if(token.equals("-")){
                    result = a - b; 
                }
                else if(token.equals("*")){
                    result = a * b; 
                }
                else if(token.equals("/")){
                    result = a/b;
                }
                stack.push(result);
            }
            else{
                // int num = Integer.parseInt(token) -> hamara number jo ki string hai use pahle integer me convert krna hoga .
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}