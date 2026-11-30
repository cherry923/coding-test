import java.util.*;

class Solution {
    public int[] solution(String[] park, String[] routes) {
        int[] answer = {};
        int h = park.length;
        int w = park[0].length();
        
        int x=0;
        int y=0;
        
        for(int i=0;  i<h; i++){
            for(int j=0; j<w; j++){
                if(park[i].charAt(j) == 'S'){
                    x=i;
                    y=j;
                }
            }
        }
        

        
        for(String route : routes){
                int nx=x;
        int ny=y;
            String[] arr = route.split(" ");
            
            String direction = arr[0];
            boolean possible = true;
            
            for(int i=0; i<Integer.parseInt(arr[1]); i++){
            
                switch(direction){
                    
                    case "E":
                        ny++;
                        break;
                    case "S":
                        nx++;
                        break;
                    case "N":
                        nx--;
                        break;
                    case "W":
                        ny--;
                        break;
                }
                if(nx < 0 || nx >= h || ny < 0 || ny >= w){
                    possible = false;
                    break;
                }
                
                if(park[nx].charAt(ny) == 'X'){
                    possible = false;
                    break;
                }
            }
            
            if(possible){
                x=nx;
                y=ny;
            }
        }
     
            return new int[]{x, y};
    }
}
