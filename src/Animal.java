import java.util.ArrayList;
public abstract class Animal extends Organism {
    final static int NORMAL_MOVE = 1;
    final static int START_AGE = 1;
    protected int move;
     static int WIDTH = 20;
     static int HEIGHT = 15;

    public Animal(World pointer, Point position, char sign, int strength, int initiative, int move, int age) {
        super(pointer, position, sign, strength, initiative, START_AGE);
        this.move = move;
    }
    @Override
    public boolean Action(Organism[][] organism, World world, ArrayList<Organism> babyOrganism, int[] humanLive,int humanplace, ArrayList<Organism> DieOrganism,ArrayList<Organism> DiePlant) {
        int xx = this.getPositionX();
        int yy = this.getPositionY();
        Point side = new Point(0, 0);
        if (this.getSign() != 'A') {
            side = side.randomSide(1);
        } else {
            side = side.randomSide(2);
        }
        //warunek na to czy moze isc
        if ((position.add(side)).getX() > (-1) && (position.add(side)).getY() > (-1) && (position.add(side)).getX() < (world.HEIGHT) && (position.add(side)).getY() < (world.WIDTH)) {
            int x = this.getPositionX() + side.getX();
            int y = this.getPositionY() + side.getY();

            if (organism[x][y] == null) {
                Point newPlace = new Point(x, y);
                this.setPosition(newPlace);
                return true;

            } else { // kolizja
               return Collision(World.organism[x][y], organism, world, babyOrganism, humanLive,DieOrganism,DiePlant);
            }
        }
        return false;
    }

    @Override
    public boolean Collision(Organism other, Organism[][] organism, World world, ArrayList<Organism> babyOrganism, int[] humanLive,ArrayList<Organism> DieOrganism,ArrayList<Organism> DiePlant) {
        Point now = this.getPosition();

        if (other.getSign() == this.getSign()) { // rozmnazanie sie
            Point babyPosition = getPointForBaby(organism, other);
            if (babyPosition != null) {
                System.out.printf("Pojawil sie nowy: " + this.getSign() + " na pozycji " + babyPosition.getX() + " " + babyPosition.getY() + "%n");
                int x = babyPosition.getX(), y = babyPosition.getY();
                organism[x][y] = this.newBaby(babyPosition);
                babyOrganism.add(organism[x][y]);
            }
            return false;
        } else if (this.getStrength() > other.getStrength()) { // mam wieksza siłe
            if (!other.defendedHimself(this)) {// organism sie nie obronił
                if (other.getSign() == 'g') {
                    this.setStrength(this.getStrength() + 3);
                    System.out.println("Zwierze: " + this.getSign() + " zwiekszylo moc o 3%n" );
                }
                int x = other.getPositionX(), y = other.getPositionY();
                Point newPlace = new Point(x, y);
                this.setPosition(newPlace);
                other.rip(this, world,DieOrganism,DiePlant);
                return true;
            }
            return false;
        } else if (this.getStrength() < other.getStrength()) {
            if (this.getSign() != 'F') {
                if (this.runAway(organism)) { // sprobuje wykonac unik
                    return true;
                } else if (!this.defendedHimself(other)) {// organism sie nie obronił
                    this.rip(other, world,DieOrganism,DiePlant);
                    return false;
                }
                return false;
            } else {
                return false;
            }
        }
        return false;
    }
    public Organism newBaby(Point babyPosition) {
        return this;
    };

    public boolean runAway(Organism[][] organism) {
        return false;
    }
    public Point getPointForBaby(Organism[][] organism, Organism other) {
        int xx = other.getPositionX();
        int yy = other.getPositionY();
        int x = this.getPositionX();
        int y = this.getPositionY();
        if ((x + 1) < HEIGHT && organism[x + 1][y] == null) {//for my
            return new Point(x + 1, y);
        } else if ((x - 1) > -1 && organism[x - 1][y] == null) {
            return new Point(x - 1, y);
        } else if ((y + 1) < WIDTH && organism[x][y + 1] == null) {
            return new Point(x, y + 1);
        } else if ((y - 1) > -1 && organism[x][y - 1] == null) {
            return new Point(x, y - 1);
        } else if ((xx + 1) < HEIGHT && organism[xx + 1][yy] == null) {//for other
            return new Point(xx + 1, yy);
        } else if ((xx - 1) > -1 && organism[xx - 1][yy] == null) {
            return new Point(xx - 1, yy);
        } else if ((yy + 1) < WIDTH && organism[xx][yy + 1] == null) {
            return new Point(xx, yy + 1);
        } else if ((yy - 1) > -1 && organism[xx][yy - 1] == null) {
            return new Point(xx, yy - 1);
        } else {
            return null;
        }
    }
}
