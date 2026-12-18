import greenfoot.*;

public class PrintedPhotos extends Collectible
{
    public PrintedPhotos()
    {
        GreenfootImage img = getImage();
        img.scale(44, 48);
        setImage(img);
    }
}