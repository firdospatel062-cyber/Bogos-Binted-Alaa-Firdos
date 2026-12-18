import greenfoot.*;
import java.util.ArrayList;

public class Alien extends Actor
{
    private int speed = 3;
    private int score = 0;
    private int talkTimer = 0;
    private ArrayList<Collectible> inventory = new ArrayList<Collectible>();
    
    public Alien()
    {
        GreenfootImage img = getImage();
        img.scale(30, 50);
        setImage(img);
    }

    public void act()
    {
        // this loops is to make the message
        if (talkTimer > 0)
        {
            talkTimer--;
            
            if (talkTimer == 0)
            {
                getWorld().showText("", 400, 560);
            }
        }
        moveAround();
        collect();
        showInventory();
        talkToCoworker();
    }

    private void moveAround()
    {
        if (Greenfoot.isKeyDown("up") || Greenfoot.isKeyDown("w"))
        {
            setLocation(getX(), getY() - speed);
            if (isTouching(Wall.class))
            {
                setLocation(getX(), getY() + speed);
            }
            else if (isTouching(Gate.class))
            {
                Gate gate = (Gate) getOneIntersectingObject(Gate.class);
                
                if(!gate.canPass(this) && gate.getY() < 300 && getY() > gate.getY())
                {
                    setLocation(getX(), getY() + speed);
                    getWorld().showText("LOCKED: " + gate.getMessage(), 400, 560);
                    talkTimer = 180;
                }
            }
        }
        if (Greenfoot.isKeyDown("down") || Greenfoot.isKeyDown("s"))
        {
            setLocation(getX(), getY() + speed);
            if (isTouching(Wall.class))
            {
                setLocation(getX(), getY() - speed);
            }
            else if (isTouching(Gate.class))
            {
                Gate gate = (Gate) getOneIntersectingObject(Gate.class);
                
                if(!gate.canPass(this) && gate.getY() > 300 && getY() < gate.getY())
                {
                    setLocation(getX(), getY() - speed);
                    getWorld().showText("LOCKED: " + gate.getMessage(), 400, 560);
                    talkTimer = 180;
                }
            }
        }
        if (Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("a"))
        {
            setLocation(getX() - speed, getY());
            if (isTouching(Wall.class))
            {
                setLocation(getX() + speed, getY());
            }
            else if (isTouching(Gate.class))
            {
                Gate gate = (Gate) getOneIntersectingObject(Gate.class);
                
                if(!gate.canPass(this))
                {
                    setLocation(getX() + speed, getY());
                    getWorld().showText("LOCKED: " + gate.getMessage(), 400, 560);
                    talkTimer = 180;
                }
            }
        }
        if (Greenfoot.isKeyDown("right") || Greenfoot.isKeyDown("d"))
        {
            setLocation(getX() + speed, getY());
            if (isTouching(Wall.class))
            {
                setLocation(getX() - speed, getY());
            }
            else if (isTouching(Gate.class))
            {
                Gate gate = (Gate) getOneIntersectingObject(Gate.class);
                
                if(!gate.canPass(this))
                {
                    setLocation(getX() - speed, getY());
                    getWorld().showText("LOCKED: " + gate.getMessage(), 400, 560);
                    talkTimer = 180;
                }
            }
        }
    }

    private void collect()
    {
        // Coffee, badge, printercard, photos and key each count as 1 item
        if (isTouching(Collectible.class))
        {
            Collectible item = (Collectible) getOneIntersectingObject(Collectible.class);

            if (item != null)
            {
                if (inventory.size() < 2)
                {
                    // Pick up the item
                    inventory.add(item);
                    getWorld().removeObject(item);

                    Greenfoot.playSound("collect.wav");
                }
                else
                {
                    // Drop the oldest item
                    Collectible oldItem = inventory.remove(0);

                    getWorld().addObject(oldItem,
                    oldItem.getOriginalX(),
                    oldItem.getOriginalY());

                    // Pick up the new item
                    inventory.add(item);
                    getWorld().removeObject(item);

                    Greenfoot.playSound("collect.wav");
                }
            }
        }
    }
    
    
    // all collectible "has..." methods for the conditional gates
    public boolean hasBadge()
    {
        for (Collectible item : inventory)
        {
            if (item instanceof Badge)
            {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasCoffee()
    {
        for (Collectible item : inventory)
        {
            if (item instanceof Coffee)
            {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasOfficeKey()
    {
        for (Collectible item : inventory)
        {
            if (item instanceof OfficeKey)
            {
                return true;
            }
        }
        return false;
    }   
    
    public boolean hasPrintAccessCard()
    {
        for (Collectible item : inventory)
        {
            if (item instanceof PrintAccessCard)
            {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasPrintedPhotos()
    {   
        for (Collectible item : inventory)
        {
            if (item instanceof PrintedPhotos)
            {
                return true;
            }
        }

        return false;
    }
    
        private void talkToCoworker()
        {
        if (isTouching(Coworker.class))
        {
            if (hasPrintedPhotos() && hasOfficeKey())
            {
                getWorld().showText("Photos Delivered! Great work!", 400, 560);
                Greenfoot.playSound("delivery.wav");
                Greenfoot.delay(100);
                Level1 lvl = (Level1) getWorld();
                lvl.stopMusic();
                Greenfoot.setWorld(new WinWorld());
                //text and button to go to next level
            }
            else if (talkTimer == 0)
            {
                getWorld().showText("Did you get your photos printed?", 400, 560);
                Greenfoot.playSound("coworker.wav");
                talkTimer = 120;
            }
        }
    }
    
    private void showInventory()
    {
        String text = "INVENTORY : ";
        
        if (hasBadge())
        {
            text += "Badge ";
        }
        
        if (hasCoffee())
        {
            text += "Coffee ";
        }
        
        if (hasOfficeKey())
        {
            text += "OfficeKey ";
        }
    
        if (hasPrintAccessCard())
        {
            text += "PrintAccessCard ";
        }

        if (hasPrintedPhotos())
        {
            text += "PrintedPhotos ";
        }

        if (inventory.size() == 0)
        {
            text = "Inventory: Empty";
        }

        getWorld().showText(text, 400, 20);
    }
}