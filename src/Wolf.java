public class Wolf extends Animal{
    final static int STRENGTH_WOLF = 9;
    final static int INITIATIVE_WOLF = 5;
    final static char SIGN_WOLF = 'W';
    public Wolf(World pointer, Point position) {
        super(pointer, position, SIGN_WOLF, STRENGTH_WOLF, INITIATIVE_WOLF, NORMAL_MOVE, START_AGE);
    }
    public Wolf(World world, Point position, int strength) {
        super(world, position, SIGN_WOLF, strength, INITIATIVE_WOLF, NORMAL_MOVE, START_AGE);
    }
    @Override
    public Organism newBaby(Point place) {
        return new Wolf(this.pointer, place);
    }
}
