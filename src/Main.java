
public class Main {

    public static void main(String[] args) {

        RPGCharacter player1 =
                new RPGCharacter("Knight", 10, 100);

        RPGCharacter player2 =
                new RPGCharacter("Guardian", 10, 100);

        Sword sword = new Sword(20);
        Shield shield = new Shield(10);

        player1.equipSword(sword);
        player1.equipShield(shield);
        player2.equipShield(shield);

        System.out.println("=== Player 1 ===");
        player1.showStatus();

        System.out.println("\n=== Player 2 ===");
        player2.showStatus();

        System.out.println("\n=== Attack ===");
        player1.attack(player2);
        player2.showStatus();

        System.out.println("\n=== Level Up ===");
        player1.levelUp();
        player1.showStatus();
    }
}
