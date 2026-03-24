import java.util.ArrayList;

public abstract class Plant extends Organism{
    final static int START_AGE = 1;
    final static int PLANT_INI = 1;
    final static int WIDTH = 20;
    final static int HEIGHT = 15;

    public Plant(World world, Point position, char sign, int strength) {
        super(world, position, sign, strength, PLANT_INI, START_AGE);
    }
    public Plant(World world, Point position, char sign, int strength, int initiative, int age) {
        super(world, position, sign, strength, initiative, age);
    }
    public boolean Action(Organism[][] organism, World world, ArrayList<Organism> BabyOrganism, int[] humanlive, int side, ArrayList<Organism> DieOrganism, ArrayList<Organism> DiePlant) {
        return false;
    }
    @Override
    public boolean Collision(Organism other, Organism[][] organism, World world, ArrayList<Organism> babyOrganism, int[] humanLive, ArrayList<Organism> DieOrganism, ArrayList<Organism> DiePlant) {
        return false;
    }
}
