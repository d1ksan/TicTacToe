import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        char[][] board = new char[3][3];
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        char currentPlayer = 'X';
        boolean gameEnded = false;

        while (!gameEnded) {
            printBoard(board);
            
            System.out.println("Игрок " + currentPlayer + ", ваш ход.");

            boolean validMove = false;
            while (!validMove) {
                System.out.print("Введите строку (1-3) и столбец (1-3) через пробел: ");
                int row = scanner.nextInt() - 1;
                int col = scanner.nextInt() - 1;

                if (row < 0 || row >= 3 || col < 0 || col >= 3) {
                    System.out.println("Координаты вне поля. Попробуйте снова.");
                } else if (board[row][col] != ' ') {
                    System.out.println("Клетка уже занята. Выберите другую.");
                } else {
                    board[row][col] = currentPlayer;
                    validMove = true;
                }
            }

            if (checkWin(board, currentPlayer)) {
                printBoard(board);
                System.out.println("Игрок " + currentPlayer + " победил!");
                gameEnded = true;
            } else if (isBoardFull(board)) {
                printBoard(board);
                System.out.println("Ничья!");
                gameEnded = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
        
        scanner.close();
    }

    public static void printBoard(char[][] board) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    public static boolean checkWin(char[][] board, char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true;
            }
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }
        return false;
    }

    public static boolean isBoardFull(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}