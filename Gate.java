import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)


public class Gate extends Actor
{
   private String item1;
   private String item2;
   private String message;
    
   public Gate(String item1, String item2, String message)
   {
        GreenfootImage img = getImage();
        img.setColor(new Color(62, 66, 74));
        img.fill();
        img.scale(85, 6);
        setImage(img);
        
        this.item1 = item1;
        this.item2 = item2;
        this.message = message;
        
   }
   
   public boolean canPass(Alien alien)
   {
       return hasItem(alien, item1) || hasItem(alien, item2);
   }
   
   private boolean hasItem(Alien alien, String item)
   {
       if (item.equals("Badge"))
       {
           return alien.hasBadge();
       }
       else if (item.equals("Coffee"))
       {
           return alien.hasCoffee();
       }
       else if (item.equals("OfficeKey"))
       {
           return alien.hasOfficeKey();
       }
       else if (item.equals("PrintAccessCard"))
       {
           return alien.hasPrintAccessCard();
       }
       else if (item.equals("PrintedPhotos"))
       {
           return alien.hasPrintedPhotos();
       }
       
       return false;
   }
   
   public String getMessage()
   {
       return message;
   }
}
