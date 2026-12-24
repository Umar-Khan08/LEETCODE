class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:stones) pq.add(i);
        while(pq.size()>1)
        {
            int x=pq.poll();
            int y=pq.poll();
            if(x==y) continue;
            else
            pq.add(Math.abs(x-y));
        } if(pq.size()==1) return pq.peek();
        return 0;
    }
}