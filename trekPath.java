package CodeSignal;
import java.util.ArrayList;
import java.util.List;

public class trekPath {
    public static void main(String[] args) {
        int[][] mountain = {
            {1, 2, 3},
            {2, 3, 4},
            {3, 5, 6}
        };
        trekPath sol = new trekPath();
        List<int[]> result = sol.pathTraverse(mountain, 0, 0);
        for (int[] currentLocation : result) {
            System.out.println("r=" + currentLocation[0] + " c=" + currentLocation[1] + " height="+ currentLocation[2]);
        }
    }
    
    public List<int[]> pathTraverse(int[][] mountain, int row, int col){
        List<int[]> path = new ArrayList<>();
        int rows = mountain.length;
        int cols = mountain[0].length;
        int[][] directions = {
            {0,1}, {1,0}, {0,-1}, {-1,0}
        };
        int currentHeight = mountain[row][col];
        int currentLocation[] = new int[]{row, col, currentHeight};
        path.add(currentLocation);
        int r = 0; 
        int c = 0;
        while(true){
            Boolean found = false;
            for(int[] dir: directions) {
                r = row + dir[0];
                c = col + dir[1];
                if (r >= 0 && r < rows && c >= 0 && c < cols && mountain[r][c] > currentHeight)  { 
                    currentHeight = mountain[r][c];
                    currentLocation = new int[]{r, c, currentHeight};
                    found = true;
                }
            }
            if(found){
                path.add(currentLocation);
                row = currentLocation[0];
                col = currentLocation[1];
            } else {
                break;
            }
           
        }
        
        return path;
    }
}
