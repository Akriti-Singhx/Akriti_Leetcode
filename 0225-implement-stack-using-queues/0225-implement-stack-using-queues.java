class MyStack {
    Queue<Integer> queue = new LinkedList<>();

    public MyStack() {
        
    }
    
    // stack me hame chahiye ki jo ele sabse last me insert hua wo sabse pahle pop ho
    public void push(int x) {
        int size = queue.size();
        queue.offer(x);   // sabse pahle element ko insert kiya 
        // but queue me sabse pahle insert kiya hua element hi pahle niklega ,agar hum iske bad koi elemnt dalenge toh wo pahle nhi nikega wo bad me niklega . stack me last me inseet kiya hua element pahle niklega toh ise stack me convert krne k liye hamne pahle insert kiye hue elemnt ko remove kr k fir se insert krna hoga taki wo pahle nikle 
        // [10,20] -> 20 remove then insert -> [20,10]

        for(int i=0; i<size; i++){
            queue.offer(queue.poll());
        }
    }
    
    public int pop() {
        return queue.poll();
    }
    
    public int top() {
        return queue.peek();
    }
    
    public boolean empty() {
        return queue.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */

 // Front → [10, 20, 30] ← Rear -> ye  hai aur hame 30 ko remove krna hai toh ab 10 ko remove karnege aur wapas se add karenge fir 20 ko remove kr k fir se add karnege , tb ye aayega Front → [30, 10, 20] -> ab poll ka use kr k 30 ko hata sakte hai .
 // Is tarah Queue ka FIFO behaviour use karke Stack ka LIFO behaviour achieve kar liya.
 // poll use karnege toh wo last inserted element ko pop karega (front elelemt)
 //size → purane elements ki count store karta hai.
 //offer(x) → new element insert karta hai.
 // queue.poll() → front element remove karta hai.
 //queue.offer() → removed element ko rear mein insert karta hai.