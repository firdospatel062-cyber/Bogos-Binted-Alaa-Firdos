import greenfoot.*;

public class Decoration extends Actor
{
    public Decoration(int width, int height, Color color, boolean round)
    {
        GreenfootImage img = new GreenfootImage(width, height);
        img.setColor(color);
        if (round)
        {
            img.fillOval(0, 0, width, height);
        }
        else
        {
            img.fillRect(0, 0, width, height);
        }
        setImage(img);
    }
}