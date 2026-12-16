class Solution {
    public int maximizeSum(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        // insert all element
        for(int ele : nums){
            pq.offer(ele);
        }
        
        int score=0;
        for(int i=0;i<k;i++){
            int max=pq.poll();
            score+=max;
            pq.offer(max+1);
        }
        return score;



    }
}