import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    private Player player;
    private int obstacleX;
    private Timer timer;
    private boolean gameOver = false;

    public GamePanel() {
        setPreferredSize(new Dimension(600, 300));
        setBackground(Color.WHITE);

        player = new Player(50, 200);
        obstacleX = 600;

        timer = new Timer(20, this); // game loop
        timer.start();

        addKeyListener(this);
        setFocusable(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            player.update();
            obstacleX -= 5;

            if (obstacleX < 0) {
                obstacleX = 600;
            }

            // collision
            if (player.getX() + 30 > obstacleX &&
                player.getX() < obstacleX + 20 &&
                player.getY() + 30 > 200) {

                gameOver = true;
            }
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // player
        g.setColor(Color.BLACK);
        g.fillRect(player.getX(), player.getY(), 30, 30);

        // obstacle
        g.setColor(Color.RED);
        g.fillRect(obstacleX, 200, 20, 30);

        if (gameOver) {
            g.drawString("GAME OVER", 250, 150);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            player.jump();
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}
}