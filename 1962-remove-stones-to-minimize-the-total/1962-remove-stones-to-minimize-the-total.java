class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:piles) pq.add(i);
        while(k>0)
        {   int x=pq.poll();
            int m=x-x/2;
            pq.add(m);
            k--;
        } int s=0;
        while(!pq.isEmpty())
        {
            s+=pq.poll();
        } return s;
    }
}