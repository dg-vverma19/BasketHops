package FlappyBird;

import java.awt.image.BufferedImage;

public class Character {
    // important fields that the player must have
    public int x, y;
    public int vy; // velocity
    public int gravity = 1; // make sure that the player keeps falling down
    public int jumpHeight = 12; // how high the player can jump
    public boolean onGround; // to check if player is on the ground or not
    public int prevY; // previous y position for collision detection
    public BufferedImage playerImage; // image for the player
    public BufferedImage playerImage2; // animation
    public String jumpSound = "FlappyBird/mixkit-game-ball-tap-2073.wav";

}
