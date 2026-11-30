public class Sword{
    private int level;
    private double baseDamage;

    public Sword(double baseDamage){
        this.level = 1 ;
        this.baseDamage = baseDamage;
    }
    public void levelUp(){
        level++;
    }

}