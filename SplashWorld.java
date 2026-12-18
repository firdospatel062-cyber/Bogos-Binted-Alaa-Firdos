import greenfoot.*;

public class SplashWorld extends World
{
    private long startTime = 0;

    public SplashWorld()
    {
        super(800, 600, 1);
        drawSplash();
    }

    public void act()
    {
        // Start the 3-second timer on the first frame
        if (startTime == 0)
        {
            startTime = System.currentTimeMillis();
        }

        // After 3000 milliseconds, go to the next screen
        if (System.currentTimeMillis() - startTime >= 3000)
        {
            Greenfoot.setWorld(new MenuWorld());
        }
    }

    // Tries both possible file names for the logo
    private GreenfootImage loadLogo()
    {
        try
        {
            return new GreenfootImage("vanier-logo.png");
        }
        catch (IllegalArgumentException e)
        {
        }

        try
        {
            return new GreenfootImage("Vanier_Logo__Red_.png");
        }
        catch (IllegalArgumentException e)
        {
        }

        return null;
    }

    private void drawSplash()
    {
        GreenfootImage bg = getBackground();
        bg.setColor(Color.WHITE);
        bg.fill();

        Color navy = new Color(35, 48, 70);
        Color gray = new Color(90, 90, 90);

        // Official Vanier logo
        GreenfootImage logo = loadLogo();
        if (logo != null)
        {
            // Fit the logo inside a 400 x 120 box, keeping its shape
            double scale = Math.min(400.0 / logo.getWidth(), 120.0 / logo.getHeight());
            logo.scale((int) (logo.getWidth() * scale), (int) (logo.getHeight() * scale));

            bg.drawImage(logo, (800 - logo.getWidth()) / 2, 40 + (120 - logo.getHeight()) / 2);
        }
        else
        {
            centerText(bg, "LOGO FILE NOT FOUND", 30, Color.RED, 80);
        }

        centerText(bg, "Vanier College", 44, navy, 195);
        centerText(bg, "Game Programming 1", 30, gray, 260);
        centerText(bg, "Course code: 420-141-VA", 24, gray, 305);

        bg.setColor(new Color(200, 200, 200));
        bg.fillRect(150, 355, 500, 2);

        centerText(bg, "Team members: Firdos Patel and Alaa El Mfadli", 24, gray, 380);
        centerText(bg, "Bogos Binted", 64, navy, 445);
    }

    // Draws a line of text in the middle of the screen
    private void centerText(GreenfootImage bg, String text, int size, Color color, int y)
    {
        GreenfootImage words = new GreenfootImage(text, size, color, Color.WHITE);
        bg.drawImage(words, (800 - words.getWidth()) / 2, y);
    }
}