package FlappyBird;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.*;

public class FlappyBird {
    static JFrame menuFrame;
    static JPanel menuPanel;
    static boolean purple, arcade;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            menuFrame = new JFrame("Basket Hops");
            menuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            menuFrame.setResizable(false);
            menuPanel = menu();
            show(menuPanel);
            menuFrame.setLocationRelativeTo(null);
            menuFrame.setVisible(true);
        });
    }

    static BufferedImage image(String name) {
        URL path = FlappyBird.class.getResource(name);
        if (path == null) throw new IllegalStateException("Missing image: " + name);
        try {
            return ImageIO.read(path);
        } catch (IOException e) {
            throw new IllegalStateException(name, e);
        }
    }

    static void show(JPanel page) {
        menuFrame.setContentPane(page);
        menuFrame.pack();
        page.revalidate();
        page.repaint();
        page.requestFocusInWindow();
    }

    static JPanel menu() {
        Artwork page = new Artwork("menu.png");
        page.button("Credits", 29, 496, 219, 75, () -> show(credits()));
        page.button("Play", 262, 496, 224, 75, () -> {
            GamePanel game = new GamePanel();
            show(game);
            game.startGameThread();
        });
        page.button("Customize", 504, 495, 230, 76, () -> show(customize()));
        return page;
    }

    static JPanel credits() {
        Artwork page = new Artwork("credits.png");
        page.button("Back", 66, 613, 603, 89, () -> show(menuPanel));
        return page;
    }

    static JPanel customize() {
        Artwork page = new Artwork("customize.png");
        JButton classic = page.button("The Classic",218,452,356,240, () -> purple=false);
        JButton retro = page.button("Retro Purple",218,758,354,236, () -> purple=true);
        JButton iconic = page.button("The Iconic",896,446,366,238, () -> arcade=false);
        JButton style = page.button("Arcade Style",894,766,368,228, () -> arcade=true);
        Runnable refresh = () -> {
            classic.setSelected(!purple);
            retro.setSelected(purple);
            iconic.setSelected(!arcade);
            style.setSelected(arcade);
        };
        page.refresh = refresh;
        refresh.run();
        page.button("Back Home",564,1086,334,60, () -> show(menuPanel));
        return page;
    }

    // Button coordinates use the original artwork's pixels, including letterboxing.
    static class Artwork extends JPanel {
        final BufferedImage art;
        final double scale;
        final int left;
        Runnable refresh = () -> {};

        Artwork(String name) {
            super(null);
            art = image(name);
            setPreferredSize(new Dimension(768,576));
            scale = Math.min(768.0 / art.getWidth(), 576.0 / art.getHeight());
            left = (768 - px(art.getWidth())) / 2;
            setBackground(new Color(art.getRGB(10,10)));
        }

        int px(int n) { return (int)Math.round(n * scale); }

        JButton button(String label, int x, int y, int w, int h, Runnable action) {
            JButton b = new JButton() {
                @Override protected void paintComponent(Graphics g) {
                    if (isSelected() || getModel().isRollover() || isFocusOwner()) {
                        g.setColor(isSelected() ? new Color(0,133,104) : Color.WHITE);
                        for (int i=0; i<3; i++)
                            g.drawRect(i,i,getWidth()-1-2*i,getHeight()-1-2*i);
                    }
                }
            };
            b.setActionCommand(label);
            b.getAccessibleContext().setAccessibleName(label);
            b.setBounds(left+px(x),px(y),px(w),px(h));
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            b.setContentAreaFilled(false);
            b.setBorderPainted(false);
            b.setRolloverEnabled(true);
            b.addActionListener(e -> { action.run(); refresh.run(); });
            add(b);
            return b;
        }

        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(art,left,0,px(art.getWidth()),px(art.getHeight()),null);
        }
    }
}
