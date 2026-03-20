//View的作用是把棋盘显示给用户

package View;

import Controller.TetrisController;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import wheelsFX.users.Shapes.Rectangle;

import java.util.ArrayList;

public class Board
{
    //保存一个Controller对象的引用，View通过它把点击事件传给Controller
    private TetrisController tetrisController;

    private Rectangle[][] cells; //二维数组，表示3*3的棋盘
    private Rectangle resetButton; //设置一个Reset按钮
    private Rectangle turnIndicator; //当前玩家指示器
    private Rectangle resultIndicator; //游戏结果指示器

    public Board()
    {
        //创建一个Controller，作用是传入当前的棋盘界面
        this.tetrisController = new TetrisController(this);

        cells = new Rectangle[3][3]; //初始化3*3的棋盘

        drawBoard();
        drawResetButton();
        drawTurnIndicator();
        drawResultIndicator();
    }

    //绘制棋盘
    private void drawBoard()
    {
        int startX = 100;
        int startY = 100;
        int cellSize = 100; //棋盘上每个格子的边长为100*100

        //用双层循环创建3*3棋盘
        for(int row = 0; row < 3; row++)
        {
            for(int col = 0; col < 3; col++)
            {
                //保存当前行号/列号，用于内部调用
                final int r = row;
                final int c = col;

                Rectangle singleCell = new Rectangle(); //创建一个小格子

                singleCell.setLocation(startX + col * cellSize, startY + row * cellSize);
                singleCell.setSize(cellSize, cellSize); //设置每一个小格子的width和height
                singleCell.setColor(Color.WHITE); //初始化每一个小格子为白色
                singleCell.setOutlineColor(Color.BLACK); //设置每一个小格子的边框颜色
                singleCell.setOutlineThickness(2); //设置每一个小格子的边框宽度

                //点击小格子时，把坐标传给Controller！！！
                singleCell.setOnMouseClicked(new EventHandler<MouseEvent>()
                {
                    @Override
                    public void handle(MouseEvent event)
                    {
                        //当用户点击这个格子时，执行这个方法
                        tetrisController.handleMove(r, c);
                    }
                } );

                cells[row][col] = singleCell; //把刚刚创建的小格子，存入二维数组的对应位置，这就成为了棋盘的一部分
            }
        }
    }

    //绘制Reset按钮
    private void drawResetButton()
    {
        resetButton = new Rectangle();
        resetButton.setLocation(450, 100);
        resetButton.setSize(120, 50);
        resetButton.setColor(Color.LIGHTGRAY);
        resetButton.setOutlineColor(Color.BLACK);
        resetButton.setOutlineThickness(2);

        //点击Reset按钮时，重置此按钮
        resetButton.setOnMouseClicked(new EventHandler<MouseEvent>()
        {
            @Override
            public void handle(MouseEvent event)
            {
                //当用户点击此按钮时，执行这个方法
                resetButton.setColor(Color.YELLOW);
                tetrisController.resetGame();
                resetButton.setColor(Color.LIGHTGREY);
            }
        });
    }

    //当前玩家指示器；蓝色代表玩家1，绿色代表玩家2
    private void drawTurnIndicator()
    {
        turnIndicator = new Rectangle();
        turnIndicator.setLocation(450, 180);
        turnIndicator.setSize(120, 50);
        turnIndicator.setColor(Color.BLUE); //初始玩家为玩家1
        turnIndicator.setOutlineColor(Color.BLACK);
        turnIndicator.setOutlineThickness(2);
    }

    /**
     * 游戏结果指示器
     * 白色：游戏进行中
     * 蓝色：玩家 1 获胜
     * 绿色：玩家 2 获胜
     * 灰色：平局
     */
    private void drawResultIndicator()
    {
        resultIndicator = new Rectangle();
        resultIndicator.setLocation(450, 260);
        resultIndicator.setSize(120, 50);
        resultIndicator.setColor(Color.WHITE); //初始玩家为玩家1
        resultIndicator.setOutlineColor(Color.BLACK);
        resultIndicator.setOutlineThickness(2);

    }

    //Controller调用这个方法，根据对应的玩家，更新棋盘上格子的颜色
    public void updateCell(int row, int col, int player)
    {
        if(player == 1)
        {
            cells[row][col].setColor(Color.BLUE);
        }

        else if(player == 2)
        {
            cells[row][col].setColor(Color.GREEN);
        }
    }

    public void updateTurnIndicator(int player)
    {
        if(player == 1)
        {
            turnIndicator.setColor(Color.BLUE);
        }

        else if(player == 2)
        {
            turnIndicator.setColor(Color.GREEN);
        }

    }

    public void showWinner(int player)
    {
        if(player == 1)
        {
            resultIndicator.setColor(Color.BLUE);
        }

        else if(player == 2)
        {
            resultIndicator.setColor(Color.GREEN);
        }

    }

    public void showDraw()
    {
        resultIndicator.setColor(Color.GREY);
    }

    //重置棋盘，即全部小格子恢复为空白状态
    public void resetBoard()
    {
        for(int row = 0; row < 3; row++)
        {
            for(int col = 0; col < 3; col++)
            {
                cells[row][col].setColor(Color.WHITE);
            }
        }

        turnIndicator.setColor(Color.BLUE);
        resultIndicator.setColor(Color.WHITE);
        resetButton.setColor(Color.LIGHTGREY);
    }
}
