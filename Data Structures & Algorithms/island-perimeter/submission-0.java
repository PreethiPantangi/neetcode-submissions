class Solution {

    private boolean[][] visited;
    private int rows;
    private int cols;
    private int[][] grid;

    public int islandPerimeter(int[][] grid) {
        
        this.grid = grid;
        rows = grid.length;
        cols = grid[0].length;
        visited = new boolean[rows][cols];

        for(int row = 0; row < rows; row++) {
            for(int col = 0; col < cols; col++) {

                if(grid[row][col] == 1) {
                    return dfs(row, col);
                }

            }
        }
        return 0;
    }

    private int dfs(int row, int col) {
        if(row < 0 || row >= rows || col < 0 || col >= cols || grid[row][col] == 0) {
            return 1;
        }

        if(visited[row][col]) return 0;

        visited[row][col] = true;
        return dfs(row, col+1) + dfs(row+1, col) + dfs(row-1, col) + dfs(row, col-1);
    }
}