import java.util.ArrayList;

public class Mlecz extends Plant{
    final static int MLECZ_STRENGTH = 0;
    final static char  MLECZ_SIGN = 'M';

    public Mlecz(World pointer, Point position) {
        super(pointer, position, MLECZ_SIGN, MLECZ_STRENGTH);
    }
    public Mlecz(World world, Point position, int strength) {
        super(world, position, MLECZ_SIGN, strength);
    }
    public Organism newBaby(Point place) {
        return new Mlecz(this.pointer, place);
    }
    public boolean Action(Organism[][] organism, World world, ArrayList<Organism> BabyOrganism, int[] humanlive, int side, ArrayList<Organism> DieOrganism, ArrayList<Organism> DiePlant) {
//        for (int i = 0; i < 3; i++) {
//            Point babyPosition = getPointForBaby(organism, this.getPositionX(),this.getPositionY());
//            if (babyPosition != null) {
//                int x = babyPosition.getX(), y = babyPosition.getY();
//                organism[x][y] = this.newBaby(babyPosition);
//                System.out.println("New baby: " + this.getSign());
//                BabyOrganism.add(organism[x][y]);
//            }
//        }
        return false;
    }
    public Point getPointForBaby(Organism[][] organism, int x, int y ) {
        if ((x + 1) < HEIGHT && organism[x + 1][y] == null) {//for my
            return new Point(x + 1, y);
        } else if ((x - 1) > -1 && organism[x - 1][y] == null) {
            return new Point(x - 1, y);
        } else if ((y + 1) < WIDTH && organism[x][y + 1] == null) {
            return new Point(x, y + 1);
        } else if ((y - 1) > -1 && organism[x][y - 1] == null) {
            return new Point(x, y - 1);
        } else {
            return null;
        }
    }
}