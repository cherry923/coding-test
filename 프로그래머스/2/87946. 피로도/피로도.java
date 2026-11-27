class Solution {
    static boolean[] visited = new boolean[8];
    static int max_count=0;
    
    public void DFS(int[][] dungeons, int depth, int k){
        
        if(max_count < depth) max_count = depth;
        
        if(depth == dungeons.length) return;
       
     
        
        for(int i=0; i<dungeons.length; i++){
            
            if(visited[i]) continue;
            
             if(k < dungeons[i][0]) continue;
            
            visited[i]= true;
            
      
            
            DFS(dungeons, depth +1, k - dungeons[i][1]);
            
  
            visited[i] = false;
            
        }
        
        
        
        
    }
    public int solution(int k, int[][] dungeons) {
        int answer = -1;
        DFS(dungeons, 0, k);
        
        return max_count;
    }
}