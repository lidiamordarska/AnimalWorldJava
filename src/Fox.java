public class Fox extends Animal{
    final static int STRENGTH_FOX = 3;
    final static int INITIATIVE_FOX = 7;
    final static char SIGN_FOX = 'F';
    public Fox(World pointer, Point position) {
        super(pointer, position, SIGN_FOX, STRENGTH_FOX, INITIATIVE_FOX, NORMAL_MOVE, START_AGE);
    }
    public Fox(World world, Point position, int strength) {
        super(world, position, SIGN_FOX, strength, INITIATIVE_FOX, NORMAL_MOVE, START_AGE);
    }
    @Override
    public Organism newBaby(Point babyPosition) {
        return new Fox(this.pointer, babyPosition);
    };
}
