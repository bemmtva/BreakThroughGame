package break_through;

public class Model {
    private char[][] board;
    private int size;
    private Player player1;
    private Player player2;
    private Player currentPlayer;

    public Model(int size) {
        this.size = size;
        board = new char[size][size];
        player1 = new Player("Player X", 'X');
        player2 = new Player("Player O", 'O');
        currentPlayer = player1; 
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i < 2) {
                    board[i][j] = 'X';
                } else if (i >= size - 2) {
                    board[i][j] = 'O'; 
                } else {
                    board[i][j] = '.'; 
                }
            }
        }
    }

    public boolean movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        if (isValidMove(fromRow, fromCol, toRow, toCol)) {
            board[toRow][toCol] = currentPlayer.getSymbol();
            board[fromRow][fromCol] = '.'; 
            if (checkWin(toRow)) {
                return true; 
            }
            switchPlayer();
            return true;
        } else {
            return false;
        }
    }

    private boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol) {
        if (fromRow < 0 || fromRow >= size || fromCol < 0 || fromCol >= size ||
            toRow < 0 || toRow >= size || toCol < 0 || toCol >= size) {
            return false;
        }

       
        if (board[fromRow][fromCol] != currentPlayer.getSymbol()) {
            return false;
        }

       
        int rowDirection = currentPlayer == player1 ? 1 : -1;
        int rowDiff = toRow - fromRow;
        int colDiff = Math.abs(toCol - fromCol);

        
        if (rowDiff == rowDirection && (colDiff == 0 || colDiff == 1)) {
            if (colDiff == 0 && board[toRow][toCol] == '.') {
                return true;
            } else if (colDiff == 1 && board[toRow][toCol] == '.') {
                return true;
            } else if (colDiff == 1 && board[toRow][toCol] != currentPlayer.getSymbol() && board[toRow][toCol] != '.') {
                return true;
            }
        }

        return false;
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public boolean checkWin(int toRow) {
        // Check if current player reached the opposite side
        if ((currentPlayer == player1 && toRow == size - 1) || (currentPlayer == player2 && toRow == 0)) {
            return true;
        }
        return false;
    }

    public void resetGame() {
        initializeBoard();
        currentPlayer = player1; 
    }

    public char[][] getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }
}
