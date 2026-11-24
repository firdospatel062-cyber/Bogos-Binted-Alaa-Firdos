import greenfoot.*;

public class Guard extends Actor
{
    private int speed = 2;
    private int messageTimer = 0;

    public Guard()
    {
        GreenfootImage img = new GreenfootImage(30, 40);

        // Legs and body
        img.setColor(new Color(30, 40, 90));
        img.fillRect(8, 30, 6, 10);
        img.fillRect(16, 30, 6, 10);
        img.fillRect(5, 15, 20, 17);

        // Head
        img.setColor(new Color(235, 190, 150));
        img.fillOval(8, 3, 14, 14);

        // Cap and sunglasses
        img.setColor(new Color(20, 25, 60));
        img.fillRect(7, 0, 16, 6);
        img.setColor(Color.BLACK);
        img.fillRect(10, 8, 10, 3);

        // Badge
        img.setColor(Color.YELLOW);
        img.fillOval(18, 19, 5, 5);

        setImage(img);
    }

    public void act()
    {
        // Patrol left and right along the corridor
        setLocation(getX() + speed, getY());
        if (getX() > 740 || getX() < 60)
        {
            speed = -speed;
        }

        // Caught the alien?
        if (isTouching(Alien.class))
        {
            Alien a = (Alien) getOneIntersectingObject(Alien.class);
            a.setLocation(60, 400);
            Greenfoot.playSound("coworker.wav");
            getWorld().showText("Caught by the guard! Back to start.", 400, 320);
            messageTimer = 120;
        }

        // Clear the message after a moment
        if (messageTimer > 0)
        {
            messageTimer = messageTimer - 1;
            if (messageTimer == 0)
            {
                getWorld().showText("", 400, 320);
            }
        }
    }
}