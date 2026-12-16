package FlappyBird;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;


public class GamePanel extends JPanel implements Runnable {
    
    // screen measurements
    final int ORGINALTITLESIZE = 16; // 16 x 16 tile
    public final int MAX_MISSES = 5;
    final int SCALE = 3; // scale the character
    public final int TILESIZE = ORGINALTITLESIZE * SCALE;
    final int MAXSCREENCOL = 16;
    final int MAXSCREENROW = 12;
    final int SCREENWIDTH = TILESIZE * MAXSCREENCOL; // 768 pixels
    final int SCREENHEIGHT = TILESIZE * MAXSCREENROW; // 576 pixels

    // other important variables 
    public BufferedImage menu; // hoop image
    public int missCounter = 0; // counter for missed hoops
    public boolean lose = false;
    public int difficultyCounter = 0; 

    // audio variables
    public String loseSound = "FlappyBird/mixkit-player-losing-or-failing-2042.wav";

    // use file objects to create file paths
    final Sound loss = new Sound(loseSound);

    // key variables
    volatile Thread gameThread;
    int fps = 60; // frames per second
    KeyHandler keyH = new KeyHandler(); // create key handler object
    Player player = new Player(this, keyH); // create player object
    Hoop hoop = new Hoop(this); // create hoop object
    int score = 0; 

    // BACK BUTTON
    private JButton backButton;

    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREENWIDTH, SCREENHEIGHT));
        this.setDoubleBuffered(true); // enable double buffering for smoother rendering
        this.addKeyListener(keyH);
        this.setBackground((Color.BLACK)); // set background color
        this.setFocusable(true); // set focusable to true so that it can receive key events


        // Create and add the back button, but keep it hidden initially
        backButton = new JButton("Back");
        backButton.setBounds(45, 250, 300, 60);
        backButton.setVisible(false);
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.WHITE);

        this.setLayout(null);
        this.add(backButton);

        backButton.addActionListener(e -> {
            gameThread = null;
            loss.close();
            player.jump.close();
            FlappyBird.show(FlappyBird.menuPanel);
        });
    }

    // thread for game loop
    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    // game loop
    @Override
    public void run() {
        double drawInterval = 1000000000/fps;
        double nextDrawTime = System.nanoTime() + drawInterval; // will draw after the draw inteval delay
        while (gameThread != null && !lose) {
            // determine current time to make sure program only does update screen 60 times per second
            update();
            repaint();
            try {
                double remainingTime = nextDrawTime - System.nanoTime(); // calculate remaining time until next draw
                remainingTime = remainingTime/1000000; // convert to milliseconds

                // if remaining time is negative, it means we are behind schedule, so we set it to 0
                if(remainingTime < 0) {
                    remainingTime = 0;
                }

                // sleep for the remaining time to maintain the desired frame rate
                // this will pause the thread for the remaining time until the next draw
                Thread.sleep((long) remainingTime);
                nextDrawTime += drawInterval;
               
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    // update function to update positions 
    public void update() {
        if (!lose) {
            hoop.update(); // update hoop position
            difficultyCounter++; // increment difficulty counter

            if (difficultyCounter % 600 == 0) {
                hoop.pullForce++;
                System.out.println("Hoop speed increased! New pullForce: " + hoop.pullForce);
            }

            // check if player intersects with hoop
            if (player.intersects(hoop)) {
                // if player is at the same position as hoop, print message
                System.out.println("Player is at the hoop position!");
                hoop.randomizeHoopPosition(); // randomize hoop position
                score++;    
            } 
            else if (hoop.x < 0 || player.onGround) {
                missCounter++; // increment miss counter
                hoop.randomizeHoopPosition();
            } 
            player.update(); // update player position

            if (missCounter >= MAX_MISSES) {
                playSound(); // play sound when player loses
                lose = true;
                SwingUtilities.invokeLater(() -> backButton.setVisible(true));
                
                // this.revalidate();
                // this.repaint();
            }
        }
    }

    @Override
    public void paintComponent (Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;

        // change the text for score and missed hoops
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("IMPACT", Font.ITALIC, 20)); // font style and size 
        g2.drawString("Score: " + score, 10, 20); // draw score on the screen
        g2.drawString("Missed: " + missCounter, 90, 20); // draw score on the screen

        // draw hoop and ball 
        hoop.drawHoop(g2, hoop.hoopImage); // draw hoop on the screen
        // if (!lose) {
        //     player.draw(g2); // draw player on the screen
        // }
        // // make sure to dispose of the graphics object

        if (lose) {
            g2.setColor(Color.RED);
            g2.setFont(new Font("IMPACT", Font.BOLD, 50)); // set
            g2.drawString("You have lost!  Your score: " + score, 90, 90); // draw score on the screen
            
        } else {
            player.draw(g2);

            // this.revalidate();
            // this.repaint();
        }
        g2.dispose();
    }


    // create sound method 
    public void playSound() {
        loss.play();
    }
}
