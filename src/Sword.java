public class Sword {

    private int level;
    private double baseDamage;

    public Sword(double baseDamage) {
        this.level = 1;
        this.baseDamage = baseDamage;
    }

    public void levelUp() {
        level++;
    }

    public int getLevel() {
        return level;
    }

    public double getDamage() {
        return baseDamage * (1 + 0.1 * level);
    }

    public double getSpeedDecrease(double r) {
        return r * (0.1 + 0.04 * level);
    }

    public Sword(Sword other) {
        this.level = other.level;
        this.baseDamage = other.baseDamage;
    }
}