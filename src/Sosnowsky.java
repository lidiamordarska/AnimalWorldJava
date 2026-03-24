import java.util.ArrayList;

public class Sosnowsky extends Plant{
    final static int SOSNOWSKY_STRENGTH = 10;
    final static char  SOSNOWSKY_SIGN = 'H';

    public Sosnowsky(World pointer, Point position) {
        super(pointer, position, SOSNOWSKY_SIGN, SOSNOWSKY_STRENGTH);
    }
    public Sosnowsky(World world, Point position, int strength) {
        super(world, position, SOSNOWSKY_SIGN, strength);
    }
    public Organism newBaby(Point place) {
        return new Sosnowsky(this.pointer, place);
    }
    @Override
    public boolean Action(Organism[][] organism, World world, ArrayList<Organism> BabyOrganism, int[] humanlive, int side, ArrayList<Organism> DieOrganism, ArrayList<Organism> DiePlant) {
            int x = this.getPositionX(), y = this.getPositionY();
            if ((x + 1) < HEIGHT && organism[x + 1][y] != null) {
                if (organism[x + 1][y].getSign() == '@') {
                    humanlive[0] = 0;
                }
                world.getOrganisms()[x+1][y].rip(this, world,DieOrganism,DiePlant);
            } else if ((x - 1) > -1 && organism[x - 1][y] != null) {
                if (organism[x - 1][y].getSign() == '@') {
                    humanlive[0] = 0;
                }
                world.getOrganisms()[x-1][y].rip(this, world,DieOrganism,DiePlant);
            } else if ((y + 1) < WIDTH && organism[x][y + 1] != null) {
                if (organism[x][y+1].getSign() == '@') {

                    humanlive[0] = 0;
                }
                world.getOrganisms()[x][y+1].rip(this, world,DieOrganism,DiePlant);
            } else if ((y - 1) > -1 && organism[x][y - 1] != null) {
                if (organism[x][y-1].getSign() == '@') {
                    humanlive[0] = 0;
                }
                world.getOrganisms()[x][y-1].rip(this, world,DieOrganism,DiePlant);
            }
            return false;
    }
}