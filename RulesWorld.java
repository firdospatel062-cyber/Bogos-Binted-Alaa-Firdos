
import greenfoot.*;

public class RulesWorld extends World
{
    public RulesWorld()
    {
        super(800, 600, 1);

        GreenfootImage bg = new GreenfootImage(800, 600);
        bg.setColor(new Color(25, 45, 55));
        bg.fill();
        setBackground(bg);

        showText("HOW TO PLAY", 400, 50);

        showText("OBJECTIVE", 400, 105);
        showText("Deliver the printed photos to your coworker.", 400, 140);
        
        showText("CONTROLS", 400, 185);
        showText("Use the arrow keys or WASD to move.", 400, 220);

        showText("INVENTORY", 400, 280);
        showText("You can only carry 3 items at a time.", 400, 315);
        showText("Collecting a fourth item drops your oldest item at its original location.", 400, 350);

        showText("GATES", 400, 410);
        showText("Unlock different rooms by collecting different items.", 400, 445);

        showText("THE GUARD", 400, 490);
        showText("Avoid the guard! If caught, you return to your starting location.", 400, 520);

        //showText("CLICK BACK TO RETURN TO THE MENU", 400, 580);

        addObject(new BackButton(), 90, 575);
    }
}
