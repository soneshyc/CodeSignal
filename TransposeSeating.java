package CodeSignal;

public class TransposeSeating {
    
    public static void main(String[] args) {
        // Restaurant seating before transposition (rows)
        int[][] seatingBefore = {
            {1, 2},
            {3, 4},
            {5, 6}
        };

        int[][] transposed = transposeSeating(seatingBefore);
        for(int i=0; i<transposed.length; ++i){
            for(int j=0; j<transposed[0].length; ++j){
                System.out.print(transposed[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] transposeSeating(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] transposed = new int[cols][rows];
        for(int i=0; i<rows; ++i){
            for(int j=0; j<cols; ++j) {
                transposed[j][i] = matrix[i][j];
            }
        }
        return transposed;
    }
}
