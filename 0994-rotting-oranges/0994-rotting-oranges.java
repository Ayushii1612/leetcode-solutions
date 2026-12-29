class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> queue = new LinkedList<>();
        int fresh = 0;

        for(int r = 0; r < m; r++){
            for(int c = 0; c < n; c++){
                if(grid[r][c] == 2){
                    queue.add(new int []{r, c});
                } else if(grid[r][c] == 1){
                    fresh++;
                }
            }
        }

        int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        int minutes = 0;

        while(!queue.isEmpty() && fresh > 0){
            int size = queue.size();

            for(int i = 0; i < size; i++){
                int[] cell = queue.remove();

                for(int[] d : dirs){
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];

                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1){
                        grid[nr][nc] = 2;
                        fresh--;
                        queue.add(new int[]{nr, nc});
                    }
                }
            }

            minutes++;
        }

        return fresh == 0 ? minutes : -1;
    }
}