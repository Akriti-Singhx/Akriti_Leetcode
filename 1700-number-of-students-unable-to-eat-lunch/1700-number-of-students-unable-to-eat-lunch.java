class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> queue = new LinkedList<>();

        for(int x: students){
            queue.offer(x);  // queue me hum sabse pahle sare students ko dal denge
        }

        int index=0;
        int count=0; // no of students jo queue me bach gae

        while(!queue.isEmpty() && count<queue.size()){

            // agar sandwich aur queue ka top match kr gya toh uss studnt ko queue se bahar kr denge aur count 0 ho jayegqa 
            if(queue.peek() == sandwiches[index]){
                queue.poll();
                index++;
                count=0;
            }
            else{   // preference match nhi hua toh use queue se remove kr k wapas se dalenge taki wo end me aa jaye aur count badh jayega.
                queue.offer(queue.poll());
                count++;
            }
        }
        return queue.size();

    }
}