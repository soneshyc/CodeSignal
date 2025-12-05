package CodeSignal;

public class SubMatrice {
    public static void main(String[] args) {
        // TODO: Define a 2D array 'board' with some 'E's and 'P's, representing empty and piece positions respectively
         char[][] board = {
                {'E', 'E', 'E', 'E'},
                {'E', 'P', 'E', 'P'},
                {'E', 'E', 'E', 'E'},
                {'E', 'E', 'E', 'E'}
        };

        int count = countSubmatricesWithE(board);

        System.out.print("Count = " + count);
    }
    
    public static int countSubmatricesWithE(char[][] board) {
        int count=0;

        int rows = board.length;
        int cols = board[0].length;
        for(int k=0; k<rows; k++){
            for (int l=0; l<cols; l++){
                int startRow = k;
                int endRow = k+3;
                int startCol = l;
                int endCol = l+3;
                if(endRow > rows || endCol > cols){
                    break;
                }
                int subMatrixRows = endRow - startRow;
                int subMatrixCols = endCol - startCol;
                int[][] subMatrix = new int[subMatrixRows][subMatrixCols];
        
                for (int i = startRow; i < endRow; i++) {
                    for (int j = startCol; j < endCol; j++) {
                        subMatrix[i - startRow][j - startCol] = board[i][j];
                    }
                }
                if(subMatrix[0][0]=='E' && subMatrix[0][2]=='E'
                    && subMatrix[2][0]=='E' && subMatrix[2][2]=='E'){
                        count++;
                    }
            }
        }
       
        return count;
    }
}
