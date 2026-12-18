import greenfoot.*;

public class BackButton extends Actor
{
    public BackButton()
    {
        Color teal = new Color(0, 180, 170);

        GreenfootImage img = new GreenfootImage(180, 50);
        img.setColor(teal);
        img.fillRect(0, 0, 180, 50);
        img.setColor(Color.WHITE);
        img.drawRect(0, 0, 179, 49);
        img.drawRect(1, 1, 177, 47);

        GreenfootImage words = new GreenfootImage("BACK TO MENU", 22, Color.WHITE, teal);
        img.drawImage(words, (180 - words.getWidth()) / 2, (50 - words.getHeight()) / 2);

        setImage(img);
    }

    public void act()
    {
        if (Greenfoot.mouseClicked(this))
        {
            Greenfoot.setWorld(new MenuWorld());
        }
    }
}