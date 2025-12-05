package CodeSignal;

public class ReflectOverSecondaryDiagonal {

    public static int[][] reflectOverSecondaryDiagonal(int[][] matrix) {
        int size = matrix.length;
        int[][] newMatrix = new int[size][size];
        for (int i = 0; i < size; ++i) {
            for(int j = 0; j < size; ++j){
                newMatrix[j][i] = matrix [size-1-i][size-1-j];
            }
        }
        return newMatrix;
    }

    public static void main(String[] args) {
        // Example square matrix to reflect over the secondary diagonal
        int[][] squareMatrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int[][] transposed = reflectOverSecondaryDiagonal(squareMatrix);
        for(int i=0; i<transposed.length; ++i){
            for(int j=0; j<transposed[0].length; ++j){
                System.out.print(transposed[i][j] + " ");
            }
            System.out.println();
        }
        
    }
}