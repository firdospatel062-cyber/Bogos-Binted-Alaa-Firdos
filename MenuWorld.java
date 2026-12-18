import greenfoot.*;

public class MenuWorld extends World
{
    private GreenfootSound music = new GreenfootSound("music.wav");
    private boolean musicOn = false;
    private Button startButton;

    public MenuWorld()
    {
        super(800, 600, 1);
        addObject(new RulesButton(), 550, 410);
        music.setVolume(40);
        drawMenu();

        startButton = new Button("START");
        addObject(startButton, 550, 320);
        prepare();
    }

    public void act()
    {
        // Start the music on the first frame
        if (!musicOn)
        {
            music.playLoop();
            musicOn = true;
        }

        // When the player clicks the button, go to the office
        if (Greenfoot.mouseClicked(startButton))
        {
            Greenfoot.playSound("button.wav");
            music.stop();
            Greenfoot.setWorld(new Level1());
        }
    }

    // Greenfoot calls this when you click Pause
    public void stopped()
    {
        music.pause();
    }

    // Greenfoot calls this when you click Run after Pause
    public void started()
    {
        if (musicOn)
        {
            music.playLoop();
        }
    }

    private void drawMenu()
    {
        Color navy = new Color(35, 48, 70);
        GreenfootImage bg = getBackground();
        bg.setColor(navy);
        bg.fill();

        // Teal bars at the top and bottom
        bg.setColor(new Color(0, 180, 170));
        bg.fillRect(0, 0, 800, 12);
        bg.fillRect(0, 588, 800, 12);

        // Title
        writeText(bg, "BOGOS BINTED?", 64, Color.WHITE, 350, 190, navy);

        // White card for the alien picture
        //bg.setColor(Color.WHITE);
        //bg.fillRect(60, 150, 250, 310);
        bg.setColor(new Color(0, 180, 170));
        bg.drawRect(40, 180, 289, 289);
        bg.drawRect(41, 181, 287, 287);

        // Alien picture
        GreenfootImage alien = new GreenfootImage("logo.png");
        int newWidth = alien.getWidth() * 280 / alien.getHeight();
        alien.scale(newWidth, 280);
        bg.drawImage(alien, 60 + (250 - newWidth) / 2, 185);
    }

    // Draws one line of text on the background
    private void writeText(GreenfootImage bg, String text, int size, Color color, int x, int y, Color backColor)
    {
        GreenfootImage words = new GreenfootImage(text, size, color, backColor);
        bg.drawImage(words, x, y);
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
    }
}