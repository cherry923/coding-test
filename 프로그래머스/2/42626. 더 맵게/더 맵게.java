import java.util.PriorityQueue;

class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        for(int sco : scoville){
            pq.offer(sco);
        }
        
        while(pq.peek() < K){
            
            if(pq.size() < 2) return -1;
            
            int a = pq.poll();
            int b = pq.poll();
            
            pq.offer(a+(b*2));
            answer++;
        }
        
        return answer;
    }
}