public class Player {
    private int x, y;
    private int velocityY;
    private boolean jumping;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityY = 0;
        this.jumping = false;
    }

    public void jump() {
        if (!jumping) {
            velocityY = -15;
            jumping = true;
        }
    }

    public void update() {
        velocityY += 1; // gravitasi
        y += velocityY;

        if (y >= 200) { // tanah
            y = 200;
            jumping = false;
            velocityY = 0;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
}