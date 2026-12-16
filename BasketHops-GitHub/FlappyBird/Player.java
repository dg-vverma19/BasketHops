package FlappyBird;

import java.awt.Graphics2D;



public class Player extends Character {
    // constructor to set values
    KeyHandler kH;
    GamePanel gP;
    final Sound jump = new Sound(jumpSound);
    private Graphics2D g2;
    public int count;

    public void setDefaultValues() {
        this.x = 200; // starting x position
        this.y = 50; // starting y position
        this.vy = 0;
        this.onGround = false; // player starts on the ground
    }

    // constructor for player
    public Player(GamePanel gP, KeyHandler kH) {
        this.kH = kH; // initialize key handler
        this.gP = gP; // initialize game panel

        setDefaultValues(); // set default values for player
        if (FlappyBird.purple) {
            playerImage = FlappyBird.image("purple.png");
            playerImage2 = playerImage;
        } else {
            playerImage = FlappyBird.image("basketball.png");
            playerImage2 = FlappyBird.image("basketball-2.png");
        }
    }

    // update method to update position of player
    public void update() {
        prevY = y;
        // first check if the player is on the ground and if they clicked space
        if (kH.jump) {
            // play jump sound 
            if (count == 0) playSound();
            vy = -jumpHeight;
            count = 1;
            // kH.jump = false; // reset jump key to false after jumping
            
        } else {
            count = 0;
        }

        if (onGround) {
            prevY = 200;
            y = 200; // reset for now to a fixed position
            onGround = false;
        }

        // apply gravity to player
        vy += gravity; // increase velocity by gravity

        // add velocity to y position
        y += vy;

        // make sure player does not go off screen
        if (y >= 500) {
            y = 500;
            vy = 0;
            onGround = true; // player is on the ground
        }
    }

    // draw method to draw player every time their position is updated
    public void draw(Graphics2D g2) {
      
        if (count == 1) {
             // if player is jumping, draw the second image
            g2.drawImage(playerImage2, x, y, gP.TILESIZE, gP.TILESIZE, null);
        } else {
             // if player is jumping, draw the second image
            g2.drawImage(playerImage, x, y, gP.TILESIZE, gP.TILESIZE, null);
        }

        
    }

        // get center for collision detection
    public int getCenterX() {
        // calculate center of hoop
        int centerX = x + 25;
        return centerX;
    }

        // get center for collision detection
    public int getCenterY() {
        // calculate center of hoop
        int centerY = y + 25;

        // print center for debugging
        //System.out.println("Hoop Center: (" + centerX + ", " + centerY + ")");

        return centerY;
    }

    public boolean intersects(Hoop hoop) {
        int playerCenterX = getCenterX();
        int playerCenterY = getCenterY();
        int prevCenterY = prevY + 25; // if your player is 50px tall

        int hoopCenterX = hoop.getCenterX();
        int hoopCenterY = hoop.getCenterY();

        // Check horizontal overlap
        boolean xOverlap = playerCenterX >= hoopCenterX - 25 && playerCenterX <= hoopCenterX + 25;
        // Check if player just crossed into the hoop from above
        boolean crossedFromTop = prevCenterY < hoopCenterY - 25 && playerCenterY >= hoopCenterY - 25 && playerCenterY <= hoopCenterY + 25;

        return xOverlap && crossedFromTop;
    }

    public void playSound() {
        jump.play();
    }
}
