public class Antelope extends Animal{
    final static int STRENGTH_ANTELOPE = 4;
    final static int INITIATIVE_ANTELOPE = 4;
    final static char SIGN_ANTELOPE = 'A';
    final static int MOVE_ANTELOPE = 2;
    public Antelope(World pointer, Point position) {
        super(pointer, position, SIGN_ANTELOPE, STRENGTH_ANTELOPE, INITIATIVE_ANTELOPE, MOVE_ANTELOPE, START_AGE);
    }
    public Antelope(World world, Point position, int strength) {
        super(world, position, SIGN_ANTELOPE, strength, INITIATIVE_ANTELOPE, MOVE_ANTELOPE, START_AGE);
    }

    @Override
    public Organism newBaby(Point place) {
        return new Antelope(this.pointer, place);
    }
    @Override
    public boolean runAway(Organism[][] organism){
        int x = this.getPositionX();
        int y = this.getPositionY();
        int number = (int)(Math.random() * 2) + 1;
        if (number == 1) {
            if ((x + 1) != HEIGHT && organism[x + 1][y] == null) {
                Point positionNew = new Point(x + 1, y);
                this.setPosition(positionNew);
            }
            else if ((x - 1) != -1 && organism[x - 1][y] == null) {
                Point positionNew = new Point(x - 1, y);
                this.setPosition(positionNew);
            }
            else if ((y + 1) != WIDTH && organism[x][y + 1] == null) {
                Point positionNew = new Point(x, y + 1);
                this.setPosition(positionNew);
            }
            else if ((y - 1) != -1 && organism[x][y - 1] == null) {
                Point positionNew = new Point(x, y - 1);
                this.setPosition(positionNew);
            }
            return true;
        }
        else if (number == 2) {
            return false;
        }
        return false;
    }
}
