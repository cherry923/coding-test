class Solution {
    static int answer=0;
    
    public void DFS(int[] numbers, int idx, int target, int result){
        
          if (idx == numbers.length) {
            if (result == target) answer++;
            return;
        }
        
        DFS(numbers, idx+1, target,result+ numbers[idx]);
        
        DFS(numbers,  idx+1, target,result - numbers[idx]);
        
        
    }
    public int solution(int[] numbers, int target) {

        DFS(numbers, 0, target, 0);
        
        return answer;
    }
    

}