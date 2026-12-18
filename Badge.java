import greenfoot.*;

public class Badge extends Collectible
{
    public Badge()
    {
        GreenfootImage img = getImage();
        img.scale(50, 25);
        setImage(img);
    }
}