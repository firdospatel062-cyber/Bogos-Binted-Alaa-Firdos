import greenfoot.*;

public class WinWorld extends World
{
    private GreenfootSound music = new GreenfootSound("music.wav");

    public WinWorld()
    {
        super(800, 600, 1);

        music.setVolume(40);
        music.playLoop();

        Color navy = new Color(35, 48, 70);
        GreenfootImage bg = getBackground();
        bg.setColor(navy);
        bg.fill();

        // Speech bubble
        bg.setColor(Color.WHITE);
        bg.fillOval(100, 30, 600, 130);
        bg.setColor(Color.BLACK);
        bg.drawOval(100, 30, 600, 130);

        // Little tail pointing down at the coworker
        int[] tailX = {385, 415, 400};
        int[] tailY = {150, 150, 185};
        bg.setColor(Color.WHITE);
        bg.fillPolygon(tailX, tailY, 3);
        bg.setColor(Color.BLACK);
        //bg.drawLine(370, 150, 395, 215);
        //bg.drawLine(430, 150, 395, 215);

        // Bubble text
        GreenfootImage words = new GreenfootImage("Finally! You brought the photos!", 30, Color.BLACK, Color.WHITE);
        bg.drawImage(words, 400 - words.getWidth() / 2, 80);

        // Coworker: shirt, head, eyes, smile
        //bg.setColor(new Color(60, 110, 160));
        //bg.fillRect(355, 310, 90, 80);
        //bg.setColor(new Color(240, 200, 160));
        //bg.fillOval(365, 235, 70, 70);
        //bg.setColor(Color.BLACK);
        //bg.fillOval(382, 258, 8, 8);
        //bg.fillOval(410, 258, 8, 8);
        //bg.drawLine(385, 285, 415, 285);

        // Desk with photos on it
        bg.setColor(new Color(150, 100, 60));
        bg.fillRect(280, 380, 240, 60);
        bg.setColor(Color.WHITE);
        bg.fillRect(330, 395, 40, 30);
        bg.fillRect(380, 395, 40, 30);
        bg.setColor(new Color(90, 170, 240));
        bg.fillRect(335, 400, 30, 14);
        bg.fillRect(385, 400, 30, 14);

        // YOU WIN text
        GreenfootImage win = new GreenfootImage("YOU WIN!", 80, Color.WHITE, navy);
        bg.drawImage(win, 400 - win.getWidth() / 2, 470);

        //putting this before the confetti so it goes over coworker
        prepare();
        
        // Confetti
        for (int i = 0; i < 60; i++)
        {
            addObject(new Confetti(),
                Greenfoot.getRandomNumber(800),
                Greenfoot.getRandomNumber(600));
        }
        
        //button to go back to menu
        addObject(new BackButton(), 100, 560);
    }

    // Greenfoot calls this when you click Run (or Run again after Pause)
    public void started()
    {
        music.playLoop();
    }

    // Greenfoot calls this when you click Pause
    public void stopped()
    {
        music.pause();
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        CoworkerPicture coworkerPicture = new CoworkerPicture();
        addObject(coworkerPicture,400,312);
        coworkerPicture.setLocation(403,280);
    }
}