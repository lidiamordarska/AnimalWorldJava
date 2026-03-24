public class cyberSheep extends Animal{
    final static int STRENGTH_CYBERSHEEP = 11;
    final static int INITIATIVE_CYBERSHEEP = 4;
    final static char SIGN_CYBERSHEEP = 'c';
    public cyberSheep(World pointer, Point position) {
        super(pointer, position, SIGN_CYBERSHEEP, STRENGTH_CYBERSHEEP, INITIATIVE_CYBERSHEEP, NORMAL_MOVE, 0);
    }
    public cyberSheep(World world, Point position, int strength) {
        super(world, position, SIGN_CYBERSHEEP, strength, INITIATIVE_CYBERSHEEP, NORMAL_MOVE, 0);
    }
    @Override
    public Organism newBaby(Point place) {
        return new cyberSheep(this.pointer, place);
    }
}
