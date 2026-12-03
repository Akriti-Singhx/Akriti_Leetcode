class Solution {
    public String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();

        String[] parts = path.split("/"); // string ko hum split karenge in unix style.

        for(String part: parts){
            if(part.equals("") || part.equals(".")){  // ignore
                continue;
            }

            else if(part.equals("..")){  // pop the element
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else{
                stack.push(part);   // else push 
            }
        }

        StringBuilder result=  new StringBuilder();
        for(String x : stack){
            result.append("/").append(x); // har element k sath / push hoga
        }

        // result me agar kuch nhi hai toh / return hoga warna result ko string me badal denge aur wo return ho jayga
        if(result.length() == 0){
            return "/";
        }else{
            return result.toString();
        }
    }
}