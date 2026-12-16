package FlappyBird;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;


public class Hoop {
    public int x, y; // position of the hoop
    public BufferedImage hoopImage; 
    public BufferedImage hoopSwish; // for swish animation
    public int pullForce = 5;

    GamePanel gP;

    public Hoop(GamePanel gP) {
        this.gP = gP; // initialize game panel

        this.x = 400;
        this.y = 350; // set initial position of hoop
        // this.vx = 0;
        this.pullForce = 1; // set pull force for hoop

        hoopImage = FlappyBird.image("hoop-picture.png");
        hoopSwish = FlappyBird.image("hoop-swish.png");
        if (FlappyBird.arcade) {
            // Keep the original sprite dimensions for collision detection.
            BufferedImage scaled = new BufferedImage(hoopImage.getWidth(), hoopImage.getHeight(),
                                                     BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = scaled.createGraphics();
            g.drawImage(FlappyBird.image("arcade.png"), 0, 0, scaled.getWidth(), scaled.getHeight(), null);
            g.dispose();
            hoopImage = scaled;
        }
    }

    // draw function
    public void drawHoop(Graphics2D g2, BufferedImage hoopImage) {
        if (hoopImage != null) {
            g2.drawImage(hoopImage, x, y, null); // draw the hoop at the specified position
        } else {
            System.out.println("Hoop image not loaded");
        }
    }

    // update method for hoop
    public void update() {
        // hoop should be going backwards in the x direction
        x -= pullForce;
    }

    // get center for collision detection
    public int getCenterX() {
        // calculate center of hoop
        int centerX = x + hoopImage.getWidth() / 2;
        // int centerY = y + hoopImage.getHeight() / 2;

        // print center for debugging
        // System.out.println("Hoop Center: (" + centerX + ", " + centerY + ")");

        return centerX;
    }

        // get center for collision detection
    public int getCenterY() {
        // calculate center of hoop
        int centerY = y + hoopImage.getHeight() / 2;

        // print center for debugging
        // System.out.println("Hoop Center: (" + centerX + ", " + centerY + ")");

        return centerY;
    }

    public void randomizeHoopPosition() {
        // randomize hoop position within a certain range
        int randomY = (int) (Math.random() * 200) + 100; // random y position between 100 and 300
        this.y = randomY; // set new y position
        this.x = 400; // reset x position to start from the right side of the screen
    }
}

