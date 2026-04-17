import java.util.Random;
import java.util.Scanner;

public class Game {
    private Player player;
    private boolean isRunning;

    public Game() {
        player = new Player();
        isRunning = true;
    }

    public void start() {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== DINO RUNNER TERMINAL ===");
        System.out.println("Ketik 'j' untuk lompat | selain itu = diam");

        while (isRunning) {
            int obstacle = rand.nextInt(3); // peluang rintangan

            System.out.println("\nSkor: " + player.getScore());
            System.out.print("Aksi kamu: ");
            String action = input.nextLine();

            if (action.equalsIgnoreCase("j")) {
                player.jump();
            } else {
                player.fall();
            }

            if (obstacle == 1) {
                System.out.println("🌵 Rintangan datang!");

                if (player.isJumping()) {
                    System.out.println("✅ Kamu berhasil lompat!");
                } else {
                    System.out.println("💀 Kamu kalah! Game Over!");
                    isRunning = false;
                    break;
                }
            } else {
                System.out.println("Aman...");
            }

            player.addScore();
        }

        System.out.println("\nSkor akhir: " + player.getScore());
    }
}