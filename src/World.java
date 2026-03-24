import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;


public class World {
    Random random = new Random();
    static int WIDTH = 20;
    static int HEIGHT = 15;
    final static double populationPercentage = 0.2;
    int round;

    static public final Organism[][] organism = new Organism[HEIGHT][WIDTH];
    static private final ArrayList<Organism> lineOfOrganism = new ArrayList<>();
    static private final ArrayList<Organism> lineOfPlant = new ArrayList<>();
    static public final ArrayList<Organism> babyPlant = new ArrayList<>();
    static public final ArrayList<Organism> babyOrganism = new ArrayList<>();
    static private final ArrayList<Organism> dieOrganism = new ArrayList<>();
    static private final ArrayList<Organism> diePlant = new ArrayList<>();

    public World() {
        Scanner scan = new Scanner(System.in);
        Scanner scann = new Scanner(System.in);
        System.out.println("Nowa gra - N czy Wczytac gre - W ");
        String p = scann.nextLine();
        if(Objects.equals(p, "N")){
            System.out.println("Podaj szerokosc: ");
            WIDTH = scan.nextInt();
            System.out.println("Podaj wysokosc: ");
            HEIGHT = scan.nextInt();
        }
        else if(Objects.equals(p, "W")){
            this.loading();
        }

        this.initiateWorld(populationPercentage);
    }

    public Organism addHuman(int N, int M) {
        Organism organismHuman = null;
        int x = N / 2, y = M / 2;
        organismHuman = new Human(this, new Point(x, y));
        return organismHuman;
    }

    public void initiateWorld(double populationPercentage) {
        this.round = 1;
        for (int i = 0; i < HEIGHT; i++) {
            for (int j = 0; j < WIDTH; j++) {
                organism[i][j] = null;
            }
        }
        putOrganismInFarm(populationPercentage);
    }

    void putOrganismInFarm(double populationPercentage) {
        organism[HEIGHT / 2][WIDTH / 2] = addHuman(HEIGHT, WIDTH);
        lineOfOrganism.add(organism[HEIGHT / 2][WIDTH / 2]);
        int number_organism = 1, withAnimal = 0;
        int[] numberofanimal = {5};
        int[] numberofplant = {5}; // pamiętać aby 2 zmienic na 5
        double population = populationPercentage * WIDTH * HEIGHT;
        int roundedPopulation = (int) Math.floor(population);
        int animal = roundedPopulation / 2, plant = roundedPopulation / 2;
        while (number_organism < animal) {
            int x = random.nextInt(HEIGHT), y = random.nextInt(WIDTH);
            if (organism[x][y] == null) {
                withAnimal = Point.choosAnimal(numberofanimal);
                organism[x][y] = addAnimal(withAnimal, x, y);
                lineOfOrganism.add(organism[x][y]);
                number_organism++;
            }
        }
        Collections.sort(lineOfOrganism, new compareByInitiative());
        number_organism = 1;
        while (number_organism < animal) {
            int x = random.nextInt(HEIGHT), y = random.nextInt(WIDTH);
            if (organism[x][y] == null) {
                withAnimal = Point.choosAnimal(numberofanimal);
                organism[x][y] = addPlant(withAnimal, x, y);
                lineOfPlant.add(organism[x][y]);
                number_organism++;
            }
        }
        Collections.sort(lineOfPlant, new compareByInitiative());
    }

    public Organism addAnimal(int withAnimal, int x, int y) {
        Organism organism = null;
        switch (withAnimal) {
            case 1: // addWolf
                organism = new Wolf(this, new Point(x, y));
                break;
            case 2: // addSheep
                organism = new Sheep(this, new Point(x, y));
                break;
            case 3: // addFox
                organism = new Fox(this, new Point(x, y));
                break;
            case 4: // addTurtle
                organism = new Turtle(this, new Point(x, y));
                break;
            case 5: // addAntelope
                organism = new Antelope(this, new Point(x, y));
                break;
            case 6:
                organism = new cyberSheep(this, new Point(x, y));
                break;
        }
        return organism;
    }

    public Organism addPlant(int withAnimal, int x, int y) {
        Organism organism = null;
        switch (withAnimal) {
            case 1: // addGrass
                organism = new Grass(this, new Point(x, y));
                break;
            case 2: // addBelladonna
                organism = new Belladonna(this, new Point(x, y));
                break;
            case 3: // addSosnowsky
                organism = new Sosnowsky(this, new Point(x, y));
                break;
            case 4: // addMlecz
                organism = new Mlecz(this, new Point(x, y));
                break;
            case 5: // addGuarana
                organism = new Guarana(this, new Point(x, y));
                break;
        }
        return organism;
    }
    public void makeTurn(int[] humanlive, int side) {
        int x, y, xx, yy;

        for (Organism keepOrganism : lineOfOrganism) {
            if (!keepOrganism.isLive()) {
                continue;
            }
            x = keepOrganism.getPositionX();
            y = keepOrganism.getPositionY();
            if (keepOrganism.getSign() == '@') {
                keepOrganism.Action(organism, keepOrganism.getPointerWorld(), babyOrganism, humanlive, side, dieOrganism, diePlant);
                xx = keepOrganism.getPositionX();
                yy = keepOrganism.getPositionY();
                organism[x][y] = null;
                organism[xx][yy] = keepOrganism;
            } else if (keepOrganism.Action(organism, keepOrganism.getPointerWorld(), babyOrganism, humanlive, side, dieOrganism, diePlant)) {
                xx = keepOrganism.getPositionX();
                yy = keepOrganism.getPositionY();
                organism[x][y] = null;
                organism[xx][yy] = keepOrganism;
            }
        }
        for (Organism keepOrganism : lineOfPlant) {
            keepOrganism.Action(organism, keepOrganism.getPointerWorld(), babyPlant, humanlive, side, dieOrganism, diePlant);
        }
        for (Organism organism : dieOrganism) {
            lineOfOrganism.remove(organism);
        }
        for (Organism organism : diePlant) {
            lineOfPlant.remove(organism);
        }
        lineOfOrganism.addAll(babyOrganism);
        lineOfPlant.addAll(babyPlant);
        Collections.sort(lineOfOrganism, new compareByInitiative());
        Collections.sort(lineOfPlant, new compareByInitiative());
        dieOrganism.clear();
        diePlant.clear();
        babyOrganism.clear();
        babyPlant.clear();
        round++;
    }

    public Organism getOrganism(int x, int y) {
        return organism[x][y];
    }

    public Organism[][] getOrganisms() {
        return organism;
    }

    public boolean kill(Organism organismToKill, ArrayList<Organism> DieOrganism, ArrayList<Organism> DiePlant) {
        if (organismToKill == null) {
            return false;
        }
        char sign = organismToKill.getSign();
        if (sign != 'M' && sign != 's' && sign != 'B' && sign != 'G' && sign != 'g') {
            DieOrganism.add(organismToKill);
        } else {
            DiePlant.add(organismToKill);
        }
        int x = organismToKill.getPositionX(), y = organismToKill.getPositionY();
        System.out.printf("Umarl : " + sign + " na pozycji " + x + " " + y +  "%n");

        organism[x][y] = null;
        return true;
    }

    public void saveing(int round) {
        try (FileWriter writer = new FileWriter("plik.txt")) {
            writer.write(WIDTH + " " + HEIGHT + " " + round + " " + Human.power + System.lineSeparator());

            for (Organism org : lineOfOrganism) {
                writer.write(org.getSign() + " " + org.getStrength() + " " + org.getInitiative() + " " + org.getPositionX() + " " + org.getPositionY() + " " + org.getAge() + " " + org.isLive() + System.lineSeparator());
            }

            for (Organism org : lineOfPlant) {
                writer.write(org.getSign() + " " + org.getStrength() + " " + org.getInitiative() + " " + org.getPositionX() + " " + org.getPositionY() + " " + org.getAge() + " " + org.isLive() + System.lineSeparator());
            }
        } catch (IOException e) {
            System.out.println("Nie udało się otworzyć pliku.");
        }
    }
    public void set_lineOfOrganismClear(){
        lineOfOrganism.clear();
    }
    public void setlineOfPlantClear(){
        lineOfPlant.clear();
    }
    public void loading() {
        try (BufferedReader reader = new BufferedReader(new FileReader("plik.txt"))) {
            String line;

            line = reader.readLine();
            String[] dimensions = line.split(" ");
            WIDTH = Integer.parseInt(dimensions[0]);
            HEIGHT = Integer.parseInt(dimensions[1]);
            round = Integer.parseInt(dimensions[2]);
            Human.power = Integer.parseInt(dimensions[3]);

            // Wyczyszczenie danych
            for (int i = 0; i < HEIGHT; i++) {
                for (int j = 0; j < WIDTH; j++) {
                    organism[i][j] = null;
                }
            }
            lineOfOrganism.clear();
            lineOfPlant.clear();

            while ((line = reader.readLine()) != null) {
                String[] organismData = line.split(" ");
                char sign = organismData[0].charAt(0);
                int strength = Integer.parseInt(organismData[1]);
                int initiative = Integer.parseInt(organismData[2]);
                int x = Integer.parseInt(organismData[3]);
                int y = Integer.parseInt(organismData[4]);
                int age = Integer.parseInt(organismData[5]);
                boolean live = Boolean.parseBoolean(organismData[6]);

                Organism newOrganism = CreateAnimal(sign, strength, initiative, x, y, age, live);
                organism[x][y] = newOrganism;

                if (sign == 'G' || sign == 'B' || sign == 'H' || sign == 'M' || sign == 'g') {
                    lineOfPlant.add(newOrganism);
                } else {
                    lineOfOrganism.add(newOrganism);
                    Collections.sort(lineOfOrganism, new compareByInitiative());
                }
            }
        } catch (IOException e) {
            System.out.println("Nie udało się wczytać pliku.");
        }
    }
    public Organism CreateAnimal(char sign, int strength, int initiative, int x, int y, int age, boolean live) {
        Organism organism = null;
        switch (sign) {
            case 'W': // addWolf
                organism = new Wolf(this, new Point(x, y));
                break;
            case 'S': // addSheep
                organism = new Sheep(this, new Point(x, y));
                break;
            case 'F': // addFox
                organism = new Fox(this, new Point(x, y));
                break;
            case 'T': // addTurtle
                organism = new Turtle(this, new Point(x, y));
                break;
            case 'A': // addAntelope
                organism = new Antelope(this, new Point(x, y));
                break;
            case 'G': // addGrass
                organism = new Grass(this, new Point(x, y));
                break;
            case 'B': // addGrass
                organism = new Belladonna(this, new Point(x, y));
                break;
            case 'H': // addGrass
                organism = new Sosnowsky(this, new Point(x, y));
                break;
            case 'M': // addGrass
                organism = new Mlecz(this, new Point(x, y));
                break;
            case 'g': // addGrass
                organism = new Guarana(this, new Point(x, y));
                break;
            case '@': // addGrass
                organism = new Human(this, new Point(x, y));
                break;
        }
        return organism;
    }
    public static ArrayList<Organism> getLineOfOrganism() {
        return new ArrayList<>(lineOfOrganism);
    }

    public static ArrayList<Organism> getLineOfPlant() {
        return new ArrayList<>(lineOfPlant);
    }

}