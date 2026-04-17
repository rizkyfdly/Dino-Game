public class Player {
    private boolean jumping;
    private int score;

    public Player() {
        this.jumping = false;
        this.score = 0;
    }

    public void jump() {
        jumping = true;
    }

    public void fall() {
        jumping = false;
    }

    public boolean isJumping() {
        return jumping;
    }

    public void addScore() {
        score++;
    }

    public int getScore() {
        return score;
    }
}