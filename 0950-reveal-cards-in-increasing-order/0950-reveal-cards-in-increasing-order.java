class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {

        Arrays.sort(deck);

        Queue<Integer> queue= new LinkedList<>();

        //storing all indices in queue
        for(int i=0; i<deck.length; i++){
            queue.offer(i);
        }

        int[] ans= new int[deck.length];

        for(int card: deck){
            int index= queue.poll();
            ans[index] = card;

            if(!queue.isEmpty()){
                queue.offer(queue.poll());
            }
        }
        return ans;
    }
}