import java.util.ArrayList;
public abstract class Organism {
    protected World pointer;
    protected Point position;
    protected char sign;
    protected int strength;
    protected int initiative;
    protected int age;
    protected boolean live;
    public Organism(World pointer, Point position, char sign, int strength,
                    int initiative, int age) {
        this.pointer = pointer;
        this.position = position;
        this.sign = sign;
        this.strength = strength;
        this.initiative = initiative;
        this.age = age;
        this.live = true;
        System.out.printf("Pojawil sie: " + this.getSign() + " na pozycji " + position.getX() + " " + position.getY() + "%n");
    }
    public boolean Action(Organism[][] organism, World world, ArrayList<Organism> BabyOrganism, int[] humanlive, int side,ArrayList<Organism> DieOrganism,ArrayList<Organism> DiePlant) {
        return false;
    }
    public boolean Collision(){
        return false;
    }
    public char getSign() {
        return sign;
    }

    public void setSign(char sign) {
        this.sign = sign;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point point) {
        this.position = point;
    }

    public int getPositionX() {
        return position.getX();
    }

    public int getPositionY() {
        return position.getY();
    }

    public int getInitiative() {
        return initiative;
    }

    public void setInitiative(int value) {
        this.initiative = value;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isLive() {
        return live;
    }

    public void setLive(boolean live) {
        this.live = live;
    }
    public World getPointerWorld() {
        return pointer;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }
    public boolean defendedHimself(Organism attacker) {return false;}
    public boolean rip(Organism attacker, World world,ArrayList<Organism> DieOrganism,ArrayList<Organism> DiePlant) {
        this.live = false;
        System.out.printf("Umarl : " + sign + " na pozycji " + this.getPositionX() + " " + this.getPositionY() +  " przez " + attacker.getSign() + "%n");
        world.kill(this,DieOrganism,DiePlant);
        return true;
    }

    public abstract boolean Collision(Organism other, Organism[][] organism, World world, ArrayList<Organism> babyOrganism, int[] humanLive, ArrayList<Organism> DieOrganism, ArrayList<Organism> DiePlant);
}
