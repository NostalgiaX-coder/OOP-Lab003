public class Shield {

    private int level;
    private double baseDefense;

    public Shield(double baseDefense) {
        this.level = 1;
        this.baseDefense = baseDefense;
    }

    public void levelUp() {
        level++;
    }

    public int getLevel() {
        return level;
    }

    public double getDefense() {
        return baseDefense * (1 + 0.05 * level);
    }

    public double getSpeedDecrease(double r) {
        return r * (0.1 + 0.08 * level);
    }

    public Shield(Shield other) {
        this.level = other.level;
        this.baseDefense = other.baseDefense;
    }
}