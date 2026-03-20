//Controller负责运行逻辑

package Controller;

import Model.Token;
import View.Board;

public class TetrisController
{
    private Board tetrisBoard; //这是View的引用，用于更新View界面
    private Token[][] board; //这是真正的棋盘，3*3，创建并初始化一个空棋盘，即所有格子都为空
    private int currentPlayer; //创建并初始化一个“当前玩家”
    private boolean gameOver; //创建并初始化游戏为“未结束”

    public TetrisController(Board tetrisBoard)
    {
        this.board = new Token[3][3];
        this.tetrisBoard = tetrisBoard;
        this.currentPlayer = 1;
        this.gameOver = false;

        initializeBoard(); //初始化棋盘
    }

    //初始化棋盘
    public void initializeBoard()
    {
        for(int row = 0; row < 3; row++)
        {
            for(int col = 0; col < 3; col++)
            {
                board[row][col] = new Token(0); //设置每一个小格子都为空
            }
        }
    }

    public void handleMove(int row, int col)
    {
        if(gameOver) //如果游戏结束，不能落子
            return;

        if(board[row][col].getValue() != 0) //如果该格子已被占用，不能落子
            return;

        board[row][col].setValue(currentPlayer); //在Model中记录当前玩家的棋子！！！

        tetrisBoard.updateCell(row, col, currentPlayer); //通知View更新界面！！！

        //每一次落子后，检查当前玩家是否获胜！！！
        if(checkWinner(currentPlayer))
        {
            gameOver = true;
            tetrisBoard.showWinner(currentPlayer);
            return;
        }

        //如果棋盘满了且当前无人获胜，则为平局
        if(isBoardFull())
        {
            gameOver = true;
            tetrisBoard.showDraw();
            return;
        }

        //切换玩家
        switchPlayer();
        tetrisBoard.updateTurnIndicator(currentPlayer);

    }

    //切换玩家
    private void switchPlayer()
    {
        if(currentPlayer == 1)
            currentPlayer = 2;

        else
            currentPlayer = 1;
    }

    //判断当前玩家是否获胜
    private boolean checkWinner(int player)
    {
        //Check 3 rows
        for(int row = 0; row < 3; row++)
        {
            if(board[row][0].getValue() == player &&
                    board[row][1].getValue() == player &&
                    board[row][2].getValue() == player)
            {
                return true;
            }
        }

        //Check 3 columns
        for(int col = 0; col < 3; col++)
        {
            if(board[0][col].getValue() == player &&
                    board[1][col].getValue() == player &&
                    board[2][col].getValue() == player)
            {
                return true;
            }
        }

        //Check the first diagonal
        if(board[0][0].getValue() == player &&
                board[1][1].getValue() == player &&
                board[2][2].getValue() == player)
        {
            return true;
        }

        //Check the second diagnoal
        if(board[0][2].getValue() == player &&
                board[1][1].getValue() == player &&
                board[2][0].getValue() == player)
        {
            return true;
        }

        return false;
    }

    //检查棋盘是否已满
    private boolean isBoardFull()
    {
        for(int row = 0; row < 3; row++)
        {
            for(int col = 0; col < 3; col++)
            {
                if(board[row][col].getValue() == 0)
                    return false;
            }
        }

        return true;
    }

    //重置游戏
    public void resetGame()
    {
        initializeBoard();
        currentPlayer = 1;
        gameOver = false;
        tetrisBoard.resetBoard();
    }

}
