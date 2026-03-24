import java.util.ArrayList;

public class Human extends Animal {

    final static int STRENGTH_HUMAN = 5;
    final static int INITIATIVE_HUMAN = 4;
    final static char SIGN_HUMAN = '@';
    static int power = 0;
    public Human(World pointer, Point position, char sign, int strength, int initiative, int move, int age) {
        super(pointer, position, sign, strength, initiative, move, age);
        this.power = power;
    }
    public Human(World pointer, Point position) {
        super(pointer, position, SIGN_HUMAN, STRENGTH_HUMAN, INITIATIVE_HUMAN, NORMAL_MOVE, START_AGE);
    }
    @Override
    public boolean Action(Organism[][] organism, World world, ArrayList<Organism> babyOrganism, int[] humanlive, int side, ArrayList<Organism> DieOrganism, ArrayList<Organism> DiePlant) {
        if (power > 5) {
            power--;
            int x = this.getPosition().getX();
            int y = this.getPosition().getY();
            if ((x + 1) < HEIGHT && organism[y][x + 1] != null) {
                world.getOrganisms()[y][x + 1].rip(this, world,DieOrganism,DiePlant);
            }
            else if ((x - 1) > -1 && organism[y][x - 1] != null) {
                world.getOrganisms()[y][x - 1].rip(this, world,DieOrganism,DiePlant);
            }
            else if ((y + 1) < WIDTH && organism[y + 1][x] != null) {
                world.getOrganisms()[y + 1][x].rip(this, world,DieOrganism,DiePlant);
            }
            else if ((y - 1) > -1 && organism[y - 1][x] != null) {
                world.getOrganisms()[y - 1][x].rip(this, world,DieOrganism,DiePlant);
            }
        }
        if (power > 0 && power <= 5) {
            power--;
        }

        Point newPlace = MoveToPlace(world, side);
        int x = newPlace.getX();
        int y = newPlace.getY();

        if (organism[x][y] == null) {
            this.setPosition(newPlace);
            return true;
        }
        else { //kolizja
            return Collision(world.getOrganisms()[x][y], organism, world, babyOrganism, humanlive,DieOrganism,DiePlant);
        }
    }
    @Override
    public boolean Collision(Organism other, Organism[][] organism, World world, ArrayList<Organism> babyorganism, int[] humanlive,ArrayList<Organism> DieOrganism,ArrayList<Organism> DiePlant) {
        Point now = this.getPosition();
            if (this.getStrength() > other.getStrength()) { //mam większą siłę
                if (!other.defendedHimself(this)) {//organism się nie obronił
                    if (other.getSign() == 'g') {
                        this.setStrength(this.getStrength() + 3);
                    }
                    int x = other.getPosition().getX();
                    int y = other.getPosition().getY();
                    Point newPlace = new Point(x, y);
                    this.setPosition(newPlace);
                    other.rip(this, world,DieOrganism,DiePlant);
                    return true;
                }
                return false;
            }
            else if (this.getStrength() < other.getStrength()) {
                humanlive[0] = 0;
                this.rip(other, world, DieOrganism, DiePlant);
                return false;
            }
        return false;
    };

    public Point MoveToPlace(World world, int side) {
        final Point West = new Point(0, -1);
        final Point South = new Point(1, 0);
        final Point East = new Point(0, 1);
        final Point North = new Point(-1, 0);
        Point position = this.getPosition();
            switch (side) {
                case 1:
                    if (position.getX() > 0) {
                        position.offset(North);
                    }
                    return position;
                case 2:
                    if (position.getX() < world.HEIGHT - 1) {
                        position.offset(South);
                    }
                    return position;
                case 4:
                    if (position.getY() < world.WIDTH - 1) {
                        position.offset(East);
                    }
                    return position;
                case 3:
                    if (position.getY() > 0) {
                        position.offset(West);
                    }
                    return position;
            }
        return position;
    }
}
