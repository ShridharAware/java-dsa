public class Q95DPTabGridTraveller {
    static int gridTraveller(int[][] grid){
        int rows = grid.length+1;
        int cols = grid[0].length+1;
        int[][] matrix = new int[rows][cols];
        matrix[1][1] = 1;
        for(int i = 1; i < rows; i++){
            for(int j = 1; j < cols; j++){
                if(i+1<rows) {
                    matrix[i + 1][j] += matrix[i][j];
                }
                if(j+1<cols) {
                    matrix[i][j + 1] += matrix[i][j];
                }
            }
        }
        return matrix[rows-1][cols-1];
    }

    public static void main(String[] args){
        int[][] grid = new int[3][3];
        System.out.println(gridTraveller(grid));
    }
}
