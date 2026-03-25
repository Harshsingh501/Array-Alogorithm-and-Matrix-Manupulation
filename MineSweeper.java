public class MineSweeper {

    public static char[][] updateBoard(char[][] board) {

        int m = board.length;
        int n = board[0].length;

        int[][] directions = {
                {-1,-1}, {-1,0}, {-1,1},
                {0,-1},          {0,1},
                {1,-1},  {1,0},  {1,1}
        };

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (board[i][j] == 'E') {

                    int count = 0;

                    for (int[] dir : directions) {

                        int newRow = i + dir[0];
                        int newCol = j + dir[1];

                        // Boundary check
                        if (newRow >= 0 && newRow < m &&
                            newCol >= 0 && newCol < n &&
                            board[newRow][newCol] == 'M') {

                            count++;
                        }
                    }

                    if (count > 0) {
                        board[i][j] = (char)(count + '0');
                    }
                }
            }
        }

        return board;
    }

    public static void main(String[] args) {

        char[][] board = {
                {'E','E','E'},
                {'E','M','E'},
                {'E','E','E'}
        };

        char[][] result = updateBoard(board);

        for (char[] row : result) {
            System.out.println(java.util.Arrays.toString(row));
        }
    }
}