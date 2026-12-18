import greenfoot.*;

// Parent class for everything the alien can collect.
// Coffee, Badge, Document, Keys, and Drink are its subclasses.
public class Collectible extends Actor
{
    private int originalX;
    private int originalY;
    
    protected void addedToWorld(World world)
    {
        originalX = getX();
        originalY = getY();
    }
    
    public int getOriginalX()
    {
        return originalX;
    }

    public int getOriginalY()
    {   
        return originalY;
    }
}