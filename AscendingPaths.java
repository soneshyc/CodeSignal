package CodeSignal;
import java.util.Arrays;

public class AscendingPaths {
     // TODO: Implement the findNextPeak function
   static int[] findNextPeak(int[][] matrix, int row, int col) {
    int rows = matrix.length;
    int cols = matrix[0].length;
    int[][] directions = {
        {0,1}, {1,0}, {0,-1}, {-1,0}
    }; // Define directions
    
    int currentHeight = matrix[row][col];
    for (int[] dir : directions) {
        int r = row + dir[0];
        int c = col + dir[1];
        
        if (r >= 0 && r < rows && c >= 0 && c < cols && matrix[r][c] > currentHeight)  { 
            // Check if the new position is higher than the current
            currentHeight = matrix[r][c]; // Return coordinates of the next higher peak
            return new int[]{r,c};
        }
    }
    
    return new int[]{row,col};
}

public static void main(String[] args) {
    int[][] trailMap = {
        {3, 5, 6},
        {4, 7, 8},
        {1, 2, 9}
    };
    
    int[] startPosition = {1, 1}; // Starting elevation
    int[] nextPeak = findNextPeak(trailMap, startPosition[0], startPosition[1]);
    
    System.out.println("Next peak at coordinates: " + Arrays.toString(nextPeak));
}
    
}
