import greenfoot.*;

public class Level1 extends World
{
    private GreenfootSound music = new GreenfootSound("music.wav");

    public Level1()
    {
        super(800, 600, 1);
        music.setVolume(40);
        music.playLoop();

        drawFloor();
        buildWalls();
        buildBreakRoom();
        buildMeetingRoom();
        buildPrinterRoom();
        buildSecurity();
        buildWorkspace();
        buildCoworkerOffice();
        
        // Player
        addObject(new Alien(), 60, 400);
        addObject(new Guard(), 400, 300);
        prepare();
        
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

    public void stopMusic()
    {
        music.stop();
    }

    // ---------- Floor ----------

    private void drawFloor()
    {
        GreenfootImage floor = getBackground();

        Color concrete = new Color(205, 208, 210);
        Color cream = new Color(248, 240, 222);
        Color sage = new Color(176, 200, 176);
        Color sand = new Color(232, 222, 200);
        Color beige = new Color(228, 212, 185);
        Color steel = new Color(200, 208, 215);
        Color woodFloor = new Color(205, 170, 125);

        // Corridor and everything else
        floor.setColor(concrete);
        floor.fill();

        // Room floors (x, y, width, height)
        paint(floor, 20, 20, 240, 220, cream);
        paint(floor, 280, 20, 240, 220, sage);
        paint(floor, 540, 20, 240, 220, sand);
        paint(floor, 20, 360, 270, 220, beige);
        paint(floor, 310, 360, 240, 220, steel);
        paint(floor, 570, 360, 210, 220, woodFloor);

        // Floor tile lines in every room
        tiles(floor, 20, 20, 240, 220);
        tiles(floor, 280, 20, 240, 220);
        tiles(floor, 540, 20, 240, 220);
        tiles(floor, 20, 360, 270, 220);
        tiles(floor, 310, 360, 240, 220);
        tiles(floor, 570, 360, 210, 220);

        // Rug under the meeting table
        paint(floor, 305, 50, 190, 150, new Color(140, 170, 145));
        paint(floor, 311, 56, 178, 138, new Color(155, 185, 160));

        // Rug in the coworker's office
        paint(floor, 618, 452, 146, 120, new Color(70, 90, 130));
        paint(floor, 624, 458, 134, 108, new Color(95, 115, 155));

        // Glowing green strip down the corridor
        floor.setColor(new Color(120, 235, 170));
        floor.fillRect(30, 298, 740, 4);

        // Glowing landing pad where the alien starts
        floor.setColor(new Color(150, 190, 165));
        floor.fillOval(26, 366, 68, 68);
        floor.setColor(new Color(90, 230, 140));
        floor.drawOval(26, 366, 67, 67);
        floor.drawOval(34, 374, 51, 51);

        // Room signs
        label(floor, "PRINTER ROOM", 100, 216);
        label(floor, "MEETING ROOM", 350, 216);
        label(floor, "BREAK ROOM", 620, 216);
        label(floor, "WORKSPACE", 110, 366);
        label(floor, "SECURITY", 395, 366);
        label(floor, "COWORKER'S OFFICE", 605, 366);
    }

    private void paint(GreenfootImage floor, int x, int y, int w, int h, Color color)
    {
        floor.setColor(color);
        floor.fillRect(x, y, w, h);
    }

    private void tiles(GreenfootImage floor, int x, int y, int w, int h)
    {
        floor.setColor(new Color(0, 0, 0, 25));
        for (int i = x; i <= x + w; i = i + 40)
        {
            floor.drawLine(i, y, i, y + h);
        }
        for (int j = y; j <= y + h; j = j + 40)
        {
            floor.drawLine(x, j, x + w, j);
        }
    }

    // A dark plaque with white text
    private void label(GreenfootImage floor, String text, int x, int y)
    {
        GreenfootImage words = new GreenfootImage(" " + text + " ", 14, Color.WHITE, new Color(45, 55, 75));
        floor.drawImage(words, x, y);
    }

    // ---------- Walls ----------

    private void buildWalls()
    {
        Color wall = new Color(62, 66, 74);

        // Outer walls
        addRoomWall(400, 10, 800, 20, wall);
        addRoomWall(400, 590, 800, 20, wall);
        addRoomWall(10, 300, 20, 600, wall);
        addRoomWall(790, 300, 20, 600, wall);

        // Wall between the top rooms and the corridor (doorways left open)
        addRoomWall(65, 250, 90, 20, wall);
        addRoomWall(275, 250, 170, 20, wall);
        addRoomWall(535, 250, 190, 20, wall);
        addRoomWall(740, 250, 80, 20, wall);

        // Wall between the corridor and the bottom rooms (doorways left open)
        addRoomWall(70, 350, 100, 20, wall);
        addRoomWall(290, 350, 180, 20, wall);
        addRoomWall(540, 350, 160, 20, wall);
        addRoomWall(740, 350, 80, 20, wall);

        // Walls between rooms
        addRoomWall(270, 130, 20, 220, wall);
        addRoomWall(530, 130, 20, 220, wall);
        addRoomWall(300, 470, 20, 220, wall);
        addRoomWall(560, 470, 20, 220, wall);

    }

    // A wall with a teal stripe through the middle
    private void addRoomWall(int x, int y, int width, int height, Color color)
    {
        addWall(x, y, width, height, color);
        Color stripe = new Color(0, 180, 170);
        if (width > height)
        {
            addDecor(x, y, width - 6, 3, stripe);
        }
        else
        {
            addDecor(x, y, 3, height - 6, stripe);
        }
    }

    // ---------- Rooms ----------

    private void buildBreakRoom()
    {

    Color wood = new Color(130, 90, 55);
    Color metal = new Color(150, 158, 166);
    Color dark = new Color(45, 50, 60);
    Color glow = new Color(90, 230, 140);
    Color white = new Color(245, 245, 245);

    addWall(565, 110, 40, 60, metal);
    addDecor(565, 95, 36, 2, dark);
    addDecor(578, 108, 3, 20, dark);

    addWall(590, 170, 60, 50, wood);
    addRound(578, 168, 9, 9, white);
    addRound(602, 175, 9, 9, white);

    addWall(710, 45, 120, 40, wood);
    addDecor(730, 42, 30, 18, dark);
    addDecor(724, 42, 16, 10, new Color(150, 200, 230));
    addDecor(760, 45, 20, 14, new Color(190, 200, 210));

    addWall(670, 45, 24, 30, dark);
    addWall(670, 35, 6, 6, glow);
    addDecor(670, 56, 16, 4, metal);
    addRound(670, 58, 6, 6, white);

    addObject(new Plant(), 555, 220);
    
    //old code for when it was on the top left
        //Color wood = new Color(130, 90, 55);
        //Color metal = new Color(150, 158, 166);
        //Color dark = new Color(45, 50, 60);
        //Color glow = new Color(90, 230, 140);
        //Color white = new Color(245, 245, 245);

        //addWall(45, 110, 40, 60, metal);   // fridge
        //addDecor(45, 95, 36, 2, dark);     // freezer line
        //addDecor(58, 108, 3, 20, dark);    // fridge handle

        //addWall(70, 170, 60, 50, wood);    // table
        //addRound(58, 168, 9, 9, white);    // mug
        //addRound(82, 175, 9, 9, white);    // mug

        //addWall(190, 45, 120, 40, wood);   // counter
        //addDecor(210, 42, 30, 18, dark);   // microwave
        //addDecor(204, 42, 16, 10, new Color(150, 200, 230)); // microwave window
        //addDecor(240, 45, 20, 14, new Color(190, 200, 210)); // sink

        //addWall(150, 45, 24, 30, dark);    // coffee machine
        //addWall(150, 35, 6, 6, glow);      // machine light
        //addDecor(150, 56, 16, 4, metal);   // drip tray
        //addRound(150, 58, 6, 6, white);    // cup

        //addObject(new Plant(), 35, 220);
    }

    private void buildMeetingRoom()
    {
        Color wood = new Color(130, 90, 55);
        Color dark = new Color(55, 60, 70);

        // Whiteboard on the wall
        addDecor(400, 31, 144, 16, new Color(120, 125, 135));
        addDecor(400, 31, 140, 12, new Color(250, 250, 250));
        addDecor(360, 31, 40, 2, new Color(60, 100, 200));
        addDecor(425, 31, 50, 2, new Color(200, 60, 60));

        addWall(400, 100, 160, 70, wood);  // conference table
        addDecor(360, 88, 24, 14, dark);   // laptop
        addDecor(360, 84, 20, 6, new Color(150, 200, 230));
        addDecor(440, 88, 24, 14, dark);   // laptop
        addDecor(440, 84, 20, 6, new Color(150, 200, 230));
        addDecor(400, 115, 24, 16, new Color(250, 250, 250)); // papers
        addRound(478, 112, 9, 9, new Color(240, 240, 240));    // cup

        addObject(new Chair(), 340, 160);
        addObject(new Chair(), 460, 160);
        addObject(new Chair(), 300, 100);
        addObject(new Chair(), 500, 100);

        addObject(new Plant(), 505, 215);
    }

    private void buildPrinterRoom()
    {
  
    Color metal = new Color(150, 158, 166);
    Color paper = new Color(240, 240, 235);
    Color glow = new Color(90, 230, 140);

    addWall(200, 70, 80, 50, metal);
    addWall(200, 52, 40, 6, glow);
    addRound(218, 68, 6, 6, new Color(200, 60, 60));
    addRound(182, 68, 6, 6, new Color(90, 230, 140));
    addDecor(200, 99, 50, 8, paper);
    addDecor(200, 101, 46, 2, new Color(200, 200, 195));

    addWall(70, 60, 40, 30, paper);
    addDecor(70, 54, 32, 2, new Color(170, 170, 165));
    addDecor(70, 62, 32, 2, new Color(170, 170, 165));

    addCabinet(125, 50);
    addCabinet(38, 140);

    //old code for when it was on the top right
        //Color metal = new Color(150, 158, 166);
        //Color paper = new Color(240, 240, 235);
        //Color glow = new Color(90, 230, 140);

        //addWall(720, 70, 80, 50, metal);   // printer
        //addWall(720, 52, 40, 6, glow);     // printer screen
        //addRound(738, 68, 6, 6, new Color(200, 60, 60));   // buttons
        //addRound(702, 68, 6, 6, new Color(90, 230, 140));
        //addDecor(720, 99, 50, 8, paper);   // printed paper coming out
        //addDecor(720, 101, 46, 2, new Color(200, 200, 195));

        //addWall(590, 60, 40, 30, paper);   // paper tray
        //addDecor(590, 54, 32, 2, new Color(170, 170, 165));
        //addDecor(590, 62, 32, 2, new Color(170, 170, 165));

        //addCabinet(645, 50);
        //addCabinet(558, 140);
    }

    private void buildSecurity()
    {
        Color metal = new Color(150, 158, 166);
        Color glow = new Color(90, 230, 140);
        Color dark = new Color(35, 40, 50);

        // Camera screens on the bottom wall
        addDecor(365, 571, 36, 14, dark);
        addDecor(365, 571, 30, 8, new Color(90, 200, 140));
        addDecor(430, 571, 36, 14, dark);
        addDecor(430, 571, 30, 8, new Color(90, 200, 140));
        addDecor(495, 571, 36, 14, dark);
        addDecor(495, 571, 30, 8, new Color(90, 200, 140));

        addWall(430, 460, 120, 40, metal); // security desk
        addWall(430, 448, 24, 8, glow);    // scanner light
        addDecor(392, 456, 24, 16, dark);  // monitor
        addDecor(392, 454, 20, 10, new Color(150, 200, 230));
        addDecor(466, 456, 24, 16, dark);  // monitor
        addDecor(466, 454, 20, 10, new Color(150, 200, 230));
        addDecor(430, 470, 30, 5, new Color(110, 118, 126)); // keyboard

        addObject(new Plant(), 525, 400);
    }

    private void buildWorkspace()
    {
        Color dark = new Color(35, 40, 50);

        addObject(new Desk(), 150, 540);
        addDecor(150, 534, 26, 16, dark);   // monitor
        addDecor(150, 532, 22, 10, new Color(150, 200, 230));
        addDecor(150, 548, 24, 6, new Color(120, 125, 135)); // keyboard
        addRound(182, 542, 9, 9, new Color(245, 245, 245));  // mug

        addObject(new Chair(), 150, 490);
        addObject(new Plant(), 265, 555);
        addCabinet(40, 556);
    }

    private void buildCoworkerOffice()
    {
        Color dark = new Color(35, 40, 50);

        addObject(new Desk(), 680, 540);
        addDecor(680, 534, 26, 16, dark);   // monitor
        addDecor(680, 532, 22, 10, new Color(150, 200, 230));
        addDecor(680, 548, 24, 6, new Color(120, 125, 135)); // keyboard
        addDecor(714, 540, 16, 12, new Color(250, 250, 250)); // papers
        addDecor(648, 548, 20, 6, new Color(230, 190, 70));   // name plate

        addObject(new Coworker(), 700, 485);
        addObject(new Plant(), 590, 420);
        addCabinet(762, 430);
    }
    // ---------- Helpers ----------

    // Adds a solid block (wall, furniture...) to the world
    private void addWall(int x, int y, int width, int height, Color color)
    {
        addObject(new Wall(width, height, color), x, y);
    }

    // Adds a decoration the alien can walk over (rectangle)
    private void addDecor(int x, int y, int width, int height, Color color)
    {
        addObject(new Decoration(width, height, color, false), x, y);
    }

    // Adds a decoration the alien can walk over (circle)
    private void addRound(int x, int y, int width, int height, Color color)
    {
        addObject(new Decoration(width, height, color, true), x, y);
    }

    // A solid filing cabinet with three drawers
    private void addCabinet(int x, int y)
    {
        Color dark = new Color(80, 86, 95);
        Color light = new Color(210, 215, 220);

        addWall(x, y, 30, 44, new Color(125, 133, 143));
        addDecor(x, y - 7, 24, 2, dark);
        addDecor(x, y + 7, 24, 2, dark);
        addDecor(x, y - 14, 10, 3, light);
        addDecor(x, y, 10, 3, light);
        addDecor(x, y + 14, 10, 3, light);
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        PrintAccessCard printAccessCard = new PrintAccessCard();
        addObject(printAccessCard,354,525);
        Badge badge = new Badge();
        addObject(badge,234,400);
        OfficeKey officeKey = new OfficeKey();
        addObject(officeKey,319,204);
        PrintedPhotos printedPhotos = new PrintedPhotos();
        addObject(printedPhotos,736,136);

        //gates
        Gate gatebreak = new Gate("Badge", "Coffee", "You need a Badge or Coffee!");
        addObject(gatebreak,664,243);
        Gate gatemeet = new Gate("Coffee", "OfficeKey", "You need the Coffee or the OfficeKey!");
        addObject(gatemeet,401,243);
        Gate gateprint = new Gate("PrintedPhotos", "PrintAccessCard", "You need a Print Access Card or the Printed Photos!");
        addObject(gateprint,148,243);
        Gate gatesec = new Gate("Badge", "PrintAccessCard", "You need a Badge or a Print Access Card!");
        addObject(gatesec,418,357);
        Gate gatecow = new Gate("OfficeKey", "OfficeKey","You need the Office Key to enter!");
        addObject(gatecow,662,357);

        officeKey.setLocation(313,205);
        badge.setLocation(244,489);
        printedPhotos.setLocation(232,131);
        Coffee coffee = new Coffee();
        addObject(coffee,739,103);
    }
}