class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int n = deck.length;
        int ans[] = new int[n];
        Arrays.sort(deck);
        Queue<Integer> q = new LinkedList<>();
        for(int i =0;i<n;i++){
            q.offer(i);
        }
        for(int i =0;i<n;i++){
            int id = q.poll();
            ans[id] = deck[i];
            if(!q.isEmpty()){
                q.offer(q.poll());
            }
        }
        return ans;
    }
}