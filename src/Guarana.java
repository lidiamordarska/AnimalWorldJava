public class Guarana extends Plant{
    final static int GUARANA_STRENGTH = 0;
    final static char GUARANA_SIGN = 'g';

    public Guarana(World pointer, Point position) {
        super(pointer, position, GUARANA_SIGN, GUARANA_STRENGTH);
    }
    public Guarana(World world, Point position, int strength) {
        super(world, position, GUARANA_SIGN, strength);
    }
    public Organism newBaby(Point place) {
        return new Guarana(this.pointer, place);
    }

}