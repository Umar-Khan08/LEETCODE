class Solution {
    public int heightChecker(int[] heights) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i:heights) pq.add(i);int c=0;
        for(int i=0;i<heights.length;i++)
        {
            if(heights[i]!=pq.peek())
            c++;
            pq.poll();
        } return c;
    }
}