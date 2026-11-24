import greenfoot.*;

public class Button extends Actor
{
    public Button(String text)
    {
        Color teal = new Color(0, 180, 170);

        GreenfootImage img = new GreenfootImage(260, 70);
        img.setColor(teal);
        img.fillRect(0, 0, 260, 70);
        img.setColor(Color.WHITE);
        img.drawRect(0, 0, 259, 69);
        img.drawRect(1, 1, 257, 67);

        GreenfootImage words = new GreenfootImage(text, 32, Color.WHITE, teal);
        img.drawImage(words, (260 - words.getWidth()) / 2, (70 - words.getHeight()) / 2);

        setImage(img);
    }
}