
public class RPGCharacter {

    private String name;
    private int level;
    private double hp;
    private int mana;
    private double baseRunSpeed;

    private Sword sword;
    private Shield shield;

    public RPGCharacter(String name, int level,
                        double baseRunSpeed) {
        this.name = name;
        this.level = level;
        this.baseRunSpeed = baseRunSpeed;

        this.hp = getMaxHP();
        this.mana = getMaxMana();

        this.sword = null;
        this.shield = null;
    }

    public int getMaxHP() {
        return 100 + 10 * level;
    }

    public int getMaxMana() {
        return 50 + 2 * level;
    }

    public int getLevel() {
        return level;
    }

    public double getHP() {
        return hp;
    }

    public int getMana() {
        return mana;
    }

    public void levelUp() {
        level++;
        hp = getMaxHP();
        mana = getMaxMana();
    }

    public void equipSword(Sword sword) {
        this.sword = new Sword(sword);
    }

    public void equipShield(Shield shield) {
        this.shield = new Shield(shield);
    }

    public void unequipSword() {
        sword = null;
    }

    public void unequipShield() {
        shield = null;
    }

    public void levelUpSword() {
        if (sword != null) {
            sword.levelUp();
        }
    }

    public void levelUpShield() {
        if (shield != null) {
            shield.levelUp();
        }
    }

    public double getRunSpeed() {

        double speed =
                baseRunSpeed * (0.1 + 0.03 * level);

        if (sword != null) {
            speed -= sword.getSpeedDecrease(baseRunSpeed);
        }

        if (shield != null) {
            speed -= shield.getSpeedDecrease(baseRunSpeed);
        }

        return Math.max(0, speed);
    }

    public void attack(RPGCharacter target) {
        if (sword != null) {
            target.takeDamage(sword.getDamage());
        }
    }

    public void takeDamage(double damage) {

        if (shield != null) {
            damage -= shield.getDefense();
        }

        damage = Math.max(0, damage);
        hp = Math.max(0, hp - damage);
    }

    public void showStatus() {
        System.out.println("Name: " + name);
        System.out.println("Level: " + level);
        System.out.println("HP: " + hp + "/" + getMaxHP());
        System.out.println("Mana: " + mana + "/" + getMaxMana());
        System.out.printf("Run Speed: %.2f%n", getRunSpeed());
    }
}
