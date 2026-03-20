//Model在这个游戏中显示的是棋子

package Model;

public class Token
{
    private int value;

    public Token(int value)
    {
        this.value = value;
    }

    public int getValue()
    {
        return value;
    }

    public void setValue(int value)
    {
        this.value = value;
    }
}
