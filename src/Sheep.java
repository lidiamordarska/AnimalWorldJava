public class Sheep extends Animal{
    final static int STRENGTH_SHEEP = 4;
    final static int INITIATIVE_SHEEP = 4;
    final static char SIGN_SHEEP = 'S';
    public Sheep(World pointer, Point position) {
        super(pointer, position, SIGN_SHEEP, STRENGTH_SHEEP, INITIATIVE_SHEEP, NORMAL_MOVE, 0);
    }
    public Sheep(World world, Point position, int strength) {
        super(world, position, SIGN_SHEEP, strength, INITIATIVE_SHEEP, NORMAL_MOVE, 0);
    }
    @Override
    public Organism newBaby(Point place) {
        return new Sheep(this.pointer, place);
    }
}
