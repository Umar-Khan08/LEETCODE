class Solution {
    public long maxKelements(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:nums) pq.add(i);
        long score=0;
        while(k!=0)
        {
           int x = pq.poll();
            score += x;
            pq.add((x + 2) / 3);
            k--;
        } return score;
    }
}