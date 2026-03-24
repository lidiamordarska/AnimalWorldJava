public class Belladonna extends Plant{
    final static int BELLADONNA_STRENGTH = 99;
    final static char BELLADONNA_SIGN = 'B';

    public Belladonna(World pointer, Point position) {
        super(pointer, position, BELLADONNA_SIGN, BELLADONNA_STRENGTH);
    }
    public Belladonna(World world, Point position, int strength) {
        super(world, position, BELLADONNA_SIGN, strength);
    }
    public Organism newBaby(Point place) {
        return new Belladonna(this.pointer, place);
    }

}
