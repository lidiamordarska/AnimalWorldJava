import java.util.ArrayList;

public class Turtle extends Animal{
    final static int STRENGTH_TURTLE = 2;
    final static int INITIATIVE_TURTLE = 1;
    final static char SIGN_TURTLE = 'T';
    final static int DEFENDED = 5;
    public Turtle(World pointer, Point position) {
        super(pointer, position, SIGN_TURTLE, STRENGTH_TURTLE, INITIATIVE_TURTLE, NORMAL_MOVE, START_AGE);
    }
    public Turtle(World world, Point position, int strength) {
        super(world, position, SIGN_TURTLE, strength, INITIATIVE_TURTLE, NORMAL_MOVE, START_AGE);
    }
    @Override
    public Organism newBaby(Point place) {
        return new Turtle(this.pointer, place);
    }
    public boolean DefendedHimself(Organism attacker) {
        if (attacker.getStrength() < DEFENDED) {
            return true;
        }
        return false;
    }

    @Override
    public boolean Action(Organism[][] organism, World world, ArrayList<Organism> babyOrganism, int[] humanLive, int humanplace, ArrayList<Organism> DieOrganism, ArrayList<Organism> DiePlant) {
        int turn = (int)(Math.random() * 4) + 1;
        if (turn == 4) {
            int xx = this.getPositionX();
            int yy = this.getPositionY();
            Point side = new Point(0, 0);
            side = side.randomSide(1);
            if ((position.add(side)).getX() > (-1) && (position.add(side)).getY() > (-1) && (position.add(side)).getX() < (HEIGHT) && (position.add(side)).getY() < (WIDTH)) {
                int x = this.getPositionX() + side.getX();
                int y = this.getPositionY() + side.getY();

                if (organism[x][y] == null) {
                    Point newPlace = new Point(x, y);
                    this.setPosition(newPlace);
                    return true;

                } else {
                    return Collision(World.organism[x][y], organism, world, babyOrganism, humanLive,DieOrganism, DiePlant);
                }
            }
        }
        return false;
    }
}
