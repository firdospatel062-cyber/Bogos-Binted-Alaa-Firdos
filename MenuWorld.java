import greenfoot.*;

public class MenuWorld extends World
{
    private GreenfootSound music = new GreenfootSound("music.wav");
    private boolean musicOn = false;
    private Button startButton;

    public MenuWorld()
    {
        super(800, 600, 1);
        music.setVolume(40);
        drawMenu();

        startButton = new Button("Start Game");
        addObject(startButton, 400, 520);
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
            Greenfoot.setWorld(new OfficeWorld());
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
        writeText(bg, "BOGOS BINTED?", 64, Color.WHITE, 190, 40, navy);

        // White card for the alien picture
        bg.setColor(Color.WHITE);
        bg.fillRect(60, 150, 250, 310);
        bg.setColor(new Color(0, 180, 170));
        bg.drawRect(60, 150, 249, 309);
        bg.drawRect(61, 151, 247, 307);

        // Alien picture
        GreenfootImage alien = new GreenfootImage("alien.png");
        int newWidth = alien.getWidth() * 280 / alien.getHeight();
        alien.scale(newWidth, 280);
        bg.drawImage(alien, 60 + (250 - newWidth) / 2, 165);

        // Description of the goal
        writeText(bg, "Your mission", 32, Color.YELLOW, 350, 160, navy);
        writeText(bg, "Collect the coffee, badge, documents", 22, Color.WHITE, 350, 215, navy);
        writeText(bg, "and printed photographs.", 22, Color.WHITE, 350, 245, navy);
        writeText(bg, "Find the keys to open the printer room.", 22, Color.WHITE, 350, 290, navy);
        writeText(bg, "Then deliver everything to your coworker!", 22, Color.WHITE, 350, 335, navy);
        writeText(bg, "Move with WASD or the arrow keys.", 22, new Color(0, 200, 190), 350, 395, navy);
    }

    // Draws one line of text on the background
    private void writeText(GreenfootImage bg, String text, int size, Color color, int x, int y, Color backColor)
    {
        GreenfootImage words = new GreenfootImage(text, size, color, backColor);
        bg.drawImage(words, x, y);
    }
}