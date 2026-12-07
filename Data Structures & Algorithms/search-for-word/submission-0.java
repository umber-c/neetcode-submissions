class Solution {
    private int ROWS, COLS;
    public boolean exist(char[][] board, String word) {
        boolean answer = false;

        ROWS = board.length;
        COLS = board[0].length;

        Deque<int[]> queue = new ArrayDeque<>();

        for (int r = 0; r < ROWS; r++){
            for (int c = 0; c < COLS; c++){
                if (board[r][c] == word.charAt(0)){
                    queue.offer(new int[] {r, c});
                }
            }
        }

        while (!queue.isEmpty()){
            int[] position = queue.poll();
            int row = position[0];
            int col = position[1];
            boolean [][] visited = new boolean[ROWS][COLS];
            if (search(board, row, col, 0, word, visited)) {
                return true;
            }
        }

        return false;


    }
    private boolean search(char[][] board, int row, int col, int index, 
                        String word, boolean[][] visited) {
        
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS || 
            visited[row][col] || board[row][col] != word.charAt(index)) {
            return false;
        }
        if (index == word.length() - 1) {
            return true;
        }
        visited[row][col] = true;
        
        if(
        search(board, row+1, col, index + 1, word, visited) ||
        search(board, row, col+1, index + 1, word, visited) ||
        search(board, row, col-1, index + 1, word, visited) ||
        search(board, row-1, col, index + 1, word, visited)
        ) {
            return true;
        }

        visited[row][col] = false;
        return false;
    }
}
