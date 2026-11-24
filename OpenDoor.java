import greenfoot.*;

public class OpenDoor extends Actor
{
    public OpenDoor()
    {
        GreenfootImage img = new GreenfootImage(70, 20);
        img.setColor(new Color(60, 160, 90));
        img.fillRect(0, 0, 70, 20);
        img.setColor(new Color(30, 100, 50));
        img.drawRect(0, 0, 69, 19);
        img.setColor(new Color(150, 90, 40));
        img.fillRect(0, 0, 10, 20);
        setImage(img);
    }
}