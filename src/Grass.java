import java.util.ArrayList;

public class Grass extends Plant{
    final static int GRASS_STRENGTH = 0;
    final static char GRASS_SIGN = 'G';

    public Grass(World pointer, Point position) {
        super(pointer, position, GRASS_SIGN, GRASS_STRENGTH);
    }
    public Grass(World world, Point position, int strength) {
        super(world, position, GRASS_SIGN, strength);
    }
    public Organism newBaby(Point place) {
        return new Grass(this.pointer, place);
    }

}
