package CodeSignal;

import java.util.ArrayList;
import java.util.List;

class Solution {
    
    private static boolean isEmptyNeighbor(char[][] board, int x, int y) {
        int rows = board.length;
        int cols = board[0].length;

        // Check that (x, y) is within board boundaries
        if (x >= 0 && x < rows && y >= 0 && y < cols) {
            if(( y>0 && board[x][y-1] == 'E')
            || y<cols-1 && board[x][y+1] == 'E')
            return true;
        }
        return false;
    }

    public static List<int[]> findPositions(char[][] board) {
        List<int[]> positions = new ArrayList<>();
        int rows = board.length;
        int cols = board[0].length;

        // TODO: Modify the code to check for empty spot with an empty neighbor to the left and right only
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == 'E') {
                    // TODO: Update the condition to check only horizontal neighbors
                    if (isEmptyNeighbor(board, i, j)) {
                        positions.add(new int[]{i, j});
                    }
                }
            }
        }
        return positions;
    }

    public static void main(String[] args) {
        char[][] board = {
                {'P', 'E', 'E', 'P'},
                {'E', 'P', 'E', 'P'},
                {'P', 'E', 'P', 'P'},
                {'P', 'E', 'P', 'E'}
        };

        List<int[]> positions = findPositions(board);

        for (int[] pos : positions) {
            System.out.println("(" + pos[0] + ", " + pos[1] + ")");
        }
    }
} 