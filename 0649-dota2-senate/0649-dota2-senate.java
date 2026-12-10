class Solution {
    public String predictPartyVictory(String senate) {
        
        Queue<Integer> radient = new LinkedList<>();
        Queue<Integer> dire = new LinkedList<>();

        int n= senate.length();

        // push the radient and dire into their respective queue
        for(int i=0; i<n; i++){
            if(senate.charAt(i) == 'R'){
                radient.offer(i);
            }else{
                dire.offer(i);
            }
        }

        // continuing unitl one queue emptirs
        // comparing each senat and pushing it to queue at last position
        while (!radient.isEmpty() && !dire.isEmpty()) {
        int r= radient.poll();
        int d= dire.poll();

        if(r<d){
            radient.offer(r+n);
        }else{
            dire.offer(d+n);
        }
    }
    // now if any queeue become empty
        if(radient.isEmpty()){
            return "Dire";
        }
        return "Radiant";
    }
}