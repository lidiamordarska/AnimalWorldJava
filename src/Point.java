import java.util.Random;
public class Point {
        private int x;
        private int y;
        private static Random random = new Random();

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

        public int getX() {
        return x;
    }

        public int getY() {
        return y;
    }

        public void set(int x, int y) {
        this.x = x;
        this.y = y;
    }

        public void setX(int x) {
        this.x = x;
    }

        public void setY(int y) {
        this.y = y;
    }

        public int refX() {
        return x;
    }

        public int refY() {
        return y;
    }

        public void offset(int x, int y) {
        this.x += x;
        this.y += y;
    }

        public void offsetX(int x) {
        this.x += x;
    }

        public void offsetY(int y) {
        this.y += y;
    }

        public void offset(Point point) {
        this.x += point.getX();
        this.y += point.getY();
    }

        public Point giveRandomPoint(int N, int M) {
        int rNumber1 = random.nextInt(N) + 1;
        int rNumber2 = random.nextInt(M) + 1;
        Point random = new Point(rNumber1, rNumber2);
        return random;
    }

        public static int choosAnimal(int[] numberofanimal) {
        int number = 0;
        if (numberofanimal[0] > 0) {
            number = numberofanimal[0];
            numberofanimal[0]--;
            return number;
        } else {
            number = random.nextInt(5) + 1; //pamiętac aby 2 zmienic na 5
            return number;
        }
    }
    public Point add(Point other) {
        return new Point(this.x + other.x, this.y + other.y);
    }
        public Point randomSide(int jump) {
            int side;
            Point move = new Point(0, 0);
            side = random.nextInt(4) + 1;
            if (side == 1) {
                Point north = new Point(0, -jump);//North
                move = north;
            } else if (side == 2) {
                Point south = new Point(0, jump);//South
                move = south;
            } else if (side == 3) {
                Point east = new Point(jump, 0);//East
                move = east;
            } else if (side == 4) {
                Point west = new Point(-jump, 0);//West
                move = west;
            }
            return move;
        }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Point point = (Point) obj;
        return x == point.x && y == point.y;
    }
}
