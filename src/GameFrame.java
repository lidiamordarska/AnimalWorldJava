import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;

public class GameFrame {
    JPanel button_panel = new JPanel();
    static JFrame frame = new JFrame();;
    private JPanel panel2;
    private JPanel panel3;
    private final World world;
    static JButton[][] buttons = new JButton[World.HEIGHT][World.WIDTH];
    final ImageIcon emptyIcon = new ImageIcon(getClass().getResource("icons/empty.jpg"));
    static final ImageIcon grassIcon = new ImageIcon(GameFrame.class.getResource("icons/grass.jpg"));
    static final ImageIcon wolfIcon = new ImageIcon(GameFrame.class.getResource("icons/wolf.jpg"));
    static final ImageIcon sheepIcon = new ImageIcon(GameFrame.class.getResource("icons/sheep.jpg"));
    static final ImageIcon turtleIcon = new ImageIcon(GameFrame.class.getResource("icons/turle.jpg"));
    static final ImageIcon antelopeIcon = new ImageIcon(GameFrame.class.getResource("icons/antylope.jpg"));
    static final ImageIcon foxIcon = new ImageIcon(GameFrame.class.getResource("icons/fox.jpg"));
    final ImageIcon humanIcon = new ImageIcon(getClass().getResource("icons/human.jpg"));
    static final ImageIcon belladonnaIcon = new ImageIcon(GameFrame.class.getResource("icons/wilcze_jagody.jpg"));
    static final ImageIcon guaranaIcon = new ImageIcon(GameFrame.class.getResource("icons/guarana.jpg"));
    static final ImageIcon sosnowskyIcon = new ImageIcon(GameFrame.class.getResource("icons/barszcz.jpg"));
    static final ImageIcon mleczIcon = new ImageIcon(GameFrame.class.getResource("icons/mlecz.jpg"));

    public GameFrame() {
        this.world = new World();
    }

    private void updateLabels(JButton[][] buttons) {
        for (int x = 0; x < World.HEIGHT; ++x) {
            for (int y = 0; y < World.WIDTH; ++y) {
                if (World.organism[x][y] != null) {
                    if (World.organism[x][y].getSign() == 'W') {
                        buttons[x][y].setIcon(wolfIcon);
                    } else if (World.organism[x][y].getSign() == 'S') {
                        buttons[x][y].setIcon(sheepIcon);
                    } else if (World.organism[x][y].getSign() == 'T') {
                        buttons[x][y].setIcon(turtleIcon);
                    } else if (World.organism[x][y].getSign() == 'F') {
                        buttons[x][y].setIcon(foxIcon);
                    } else if (World.organism[x][y].getSign() == '@') {
                        buttons[x][y].setIcon(humanIcon);
                    } else if (World.organism[x][y].getSign() == 'A') {
                        buttons[x][y].setIcon(antelopeIcon);
                    } else if (World.organism[x][y].getSign() == 'G') {
                        buttons[x][y].setIcon(grassIcon);
                    } else if (World.organism[x][y].getSign() == 'g') {
                        buttons[x][y].setIcon(guaranaIcon);
                    } else if (World.organism[x][y].getSign() == 'M') {
                        buttons[x][y].setIcon(mleczIcon);
                    } else if (World.organism[x][y].getSign() == 'H') {
                        buttons[x][y].setIcon(sosnowskyIcon);
                    } else if (World.organism[x][y].getSign() == 'B') {
                        buttons[x][y].setIcon(belladonnaIcon);
                    }else if (World.organism[x][y].getSign() == 'c') {
                        buttons[x][y].setIcon(sheepIcon);
                    }
                } else {
                    buttons[x][y].setIcon(emptyIcon);
                }
            }
        }
    }

    public void updatePanel(){
        panel3.removeAll();
        JLabel helloLabel = new JLabel("");
        helloLabel.setFont(new Font("Name of game", Font.PLAIN, 20));
        helloLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(helloLabel);
        JLabel sheepLabel = new JLabel("sheepIcon", sheepIcon, SwingConstants.CENTER);
        sheepLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(sheepLabel);
        JLabel turtleLabel = new JLabel("turtleIcon", turtleIcon, SwingConstants.CENTER);
        turtleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(turtleLabel);
        JLabel antelopeLabel = new JLabel("antelopeIcon", antelopeIcon, SwingConstants.CENTER);
        antelopeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(antelopeLabel);
        JLabel foxLabel = new JLabel("foxIcon", foxIcon, SwingConstants.CENTER);
        foxLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(foxLabel);
        JLabel wolfLabel = new JLabel("wolfIcon", wolfIcon, SwingConstants.CENTER);
        wolfLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(wolfLabel);
        JLabel grassLabel = new JLabel("grassIcon", grassIcon, SwingConstants.CENTER);
        grassLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(grassLabel);
        JLabel guaranaLabel = new JLabel("guaranaIcon", guaranaIcon, SwingConstants.CENTER);
        guaranaLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(guaranaLabel);
        JLabel mleczLabel = new JLabel("mleczIcon", mleczIcon, SwingConstants.CENTER);
        mleczLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(mleczLabel);
        JLabel sosnowskyLabel = new JLabel("sosnowskyIcon", sosnowskyIcon, SwingConstants.CENTER);
        sosnowskyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(sosnowskyLabel);
        JLabel belladonnaLabel = new JLabel("belladonnaIcon", belladonnaIcon, SwingConstants.CENTER);
        belladonnaLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(belladonnaLabel);
        JLabel cyberSheepLabel = new JLabel("cyberSheepIcon", sheepIcon, SwingConstants.CENTER);
        belladonnaLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(belladonnaLabel);
        JLabel humanLabel = new JLabel("Power =  " + Human.power, humanIcon, SwingConstants.CENTER);
        humanLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel3.add(humanLabel);
        JLabel label = new JLabel("Roud =  " + world.round);
        panel3.add(label);
        panel3.revalidate(); // odśwież panel3
    }

    public void gui(int[] humanlive) {
        panel2 = new JPanel();
        panel3 = new JPanel();
        frame.setPreferredSize(new Dimension((World.WIDTH*30*2), (int) (World.HEIGHT*30*1.5))); // wielkość okna
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("Lidia Mordarska - 197859");
        frame.setVisible(true);

        // dodanie labeli do panelu 2
        panel2.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        //panel2.setLayout(new GridLayout(World.HEIGHT, World.WIDTH));
        frame.setPreferredSize(new Dimension((World.WIDTH*30*2 + 100), (int) (World.HEIGHT*30*2 + 100)));

        button_panel.setLayout(new GridLayout(World.HEIGHT, World.WIDTH));

        // Creating buttons
        for (int i = 0; i < World.HEIGHT; i++) {
            for (int j = 0; j < World.WIDTH; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        click(e);
                    }
                });
                buttons[i][j].setPreferredSize(new Dimension(35, 35));
                button_panel.add(buttons[i][j]);
                ImageIcon icon = emptyIcon;
                buttons[i][j].setIcon(icon);
                buttons[i][j].setFocusable(false);
            }
        }

        panel2.add(button_panel);
        frame.add(panel2, BorderLayout.WEST);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);

        panel3.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel3.setLayout(new FlowLayout());
        panel3.setPreferredSize(new Dimension(300, 900));
        updatePanel();

        frame.addKeyListener(new KeyListener() {
        @Override
        public void keyTyped(KeyEvent e) {
                }
        @Override
        public void keyPressed(KeyEvent e) {
            if(e.getKeyCode() == KeyEvent.VK_LEFT) {
                System.out.println("VK_LEFT");
                world.makeTurn(humanlive, 3);
                updateLabels(buttons);
                panel2.revalidate();
                updatePanel();
            }else if(e.getKeyCode() == KeyEvent.VK_UP){
                System.out.println("VK_UP");
                world.makeTurn(humanlive, 1);
                updateLabels(buttons);
                panel2.revalidate();
                updatePanel();
            }else if(e.getKeyCode() == KeyEvent.VK_RIGHT){
                System.out.println("VK_RIGHT");
                world.makeTurn(humanlive, 4);
                updateLabels(buttons);
                panel2.revalidate();
                updatePanel();
            }else if(e.getKeyCode() == KeyEvent.VK_DOWN){
                System.out.println("VK_DOWN");
                world.makeTurn(humanlive, 2);
                updateLabels(buttons);
                panel2.revalidate();
                updatePanel();
            }else if(e.getKeyCode() == KeyEvent.VK_S) {
                System.out.println("VK_S");
                world.saveing(world.round);
            }
            else if(e.getKeyCode() == KeyEvent.VK_P){
                System.out.println("VK_P");
                if(Human.power==0){
                    Human.power = 10;
                }
            }

        }
        @Override
        public void keyReleased(KeyEvent e) {
                }
                });

        frame.add(panel3, BorderLayout.EAST);
        frame.pack();
    }
    public void click(ActionEvent e) {
        Object source = e.getSource();
        if (source instanceof JButton) {
            JButton clickedButton = (JButton) source;
            for (int i = 0; i < World.HEIGHT; i++) {
                for (int j = 0; j < World.WIDTH; j++) {
                    if (buttons[i][j] == clickedButton) {
                        String[] list = {"Antelope", "Belladona", "Fox", "Grass", "Guarana", "Sosnowsky", "Sheep", "Mlecz", "Turtle", "Wolf", "cyberSheep"};
                        String selectedOption = (String) JOptionPane.showInputDialog(null, "Choose an organism",
                                "Organism Selection", JOptionPane.QUESTION_MESSAGE, null, list, list[0]);
                        if (selectedOption != null) {
                            Point position = new Point(i, j);
                            Organism newOrganism = createNewOrganism(selectedOption, position);
                            World.organism[position.getX()][position.getY()] = newOrganism;
                            updateLabels(buttons);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    //ta funkcje moge przeniesc do world
    public Organism createNewOrganism(String symbol, Point position){
        switch(symbol){
            case "Wolf":
                Wolf wolf = new Wolf( this.world,position);
                World.babyOrganism.add(wolf);
                return wolf;
            case "Sheep":
                Sheep sheep = new Sheep(this.world,position);
                World.babyOrganism.add(sheep);
                return sheep;

            case "Fox":
                Fox fox = new Fox(this.world,position);
                World.babyOrganism.add(fox);
                return fox;

            case "Turtle":
                Turtle turtle = new Turtle(this.world,position);
                World.babyOrganism.add(turtle);
                return turtle;
            case "Antelope":
                Antelope antelope = new Antelope(this.world,position);
                World.babyOrganism.add(antelope);
                return antelope;
            case "Guarana":
                Guarana guarana = new Guarana(this.world,position);
                World.babyPlant.add(guarana);
                return guarana;

            case "Grass":
                Grass grass = new Grass(this.world,position);
                World.babyPlant.add(grass);
                return grass;

            case "Mlecz":
                Mlecz mlecz = new Mlecz(this.world,position);
                World.babyPlant.add(mlecz);
                return mlecz;

            case "Sosnowsky":
                Sosnowsky sosnowsky = new Sosnowsky(this.world, position);
                World.babyPlant.add(sosnowsky);
                return sosnowsky;

            case "Belladona":
                Belladonna belladonna = new Belladonna(this.world, position);
                World.babyPlant.add(belladonna);
                return belladonna;
            case "cyberSheep":
                cyberSheep cyberSheep = new cyberSheep(this.world, position);
                World.babyOrganism.add(cyberSheep);
                return cyberSheep;
            default:
                throw new IllegalStateException("Unexpected value: " + symbol);
        }
    }
    public void readFileReloadGui() {
        try (BufferedReader reader = new BufferedReader(new FileReader("plik.txt"))) {
            String line;

            line = reader.readLine();
            String[] dimensions = line.split(" ");
            World.WIDTH = Integer.parseInt(dimensions[0]);
            World.HEIGHT = Integer.parseInt(dimensions[1]);
            world.round = Integer.parseInt(dimensions[2]);
            int humanPower = Integer.parseInt(dimensions[3]);

            // Dispose of the current frame
            //frame.dispose();

            // Create and show the new frame
            frame = new JFrame();
            frame.setPreferredSize(new Dimension((World.WIDTH * 30 * 2), (int) (World.HEIGHT * 30 * 1.5))); // size of the window
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setTitle("Lidia Mordarska - 197859");
            frame.setVisible(true);

            panel2 = new JPanel();
            panel3 = new JPanel();
            button_panel = new JPanel();

            // Set up the new GUI components as needed
            panel2.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            button_panel.setLayout(new GridLayout(World.HEIGHT, World.WIDTH));

            // Creating buttons
            for (int i = 0; i < World.HEIGHT; i++) {
                for (int j = 0; j < World.WIDTH; j++) {
                    buttons[i][j] = new JButton();
                    buttons[i][j].addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            click(e);
                        }
                    });
                    buttons[i][j].setPreferredSize(new Dimension(35, 35));
                    button_panel.add(buttons[i][j]);
                    ImageIcon icon = emptyIcon;
                    buttons[i][j].setIcon(icon);
                    buttons[i][j].setFocusable(false);
                }
            }

            panel2.add(button_panel);
            frame.add(panel2, BorderLayout.WEST);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);

            panel3.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            panel3.setLayout(new FlowLayout());
            panel3.setPreferredSize(new Dimension(300, 900));
            updatePanel();
            int[] humanlive = {1};
            frame.addKeyListener(new KeyListener() {
                @Override
                public void keyTyped(KeyEvent e) {
                }

                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                        System.out.println("VK_LEFT");
                        world.makeTurn(humanlive, 3);
                        updateLabels(buttons);
                        panel2.revalidate();
                        updatePanel();
                    } else if (e.getKeyCode() == KeyEvent.VK_UP) {
                        System.out.println("VK_UP");
                        world.makeTurn(humanlive, 1);
                        updateLabels(buttons);
                        panel2.revalidate();
                        updatePanel();
                    } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                        System.out.println("VK_RIGHT");
                        world.makeTurn(humanlive, 4);
                        updateLabels(buttons);
                        panel2.revalidate();
                        updatePanel();
                    } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
                        System.out.println("VK_DOWN");
                        world.makeTurn(humanlive, 2);
                        updateLabels(buttons);
                        panel2.revalidate();
                        updatePanel();
                    } else if (e.getKeyCode() == KeyEvent.VK_S) {
                        System.out.println("VK_S");
                        world.saveing(world.round);

                    } else if (e.getKeyCode() == KeyEvent.VK_P) {
                        System.out.println("VK_P");
                        if (Human.power == 0) {
                            Human.power = 10;
                        }
                    }

                }

                @Override
                public void keyReleased(KeyEvent e) {
                }
            });

            frame.add(panel3, BorderLayout.EAST);
            frame.pack();


            while ((line = reader.readLine()) != null) {
                String[] organismData = line.split(" ");
                char sign = organismData[0].charAt(0);
                int strength = Integer.parseInt(organismData[1]);
                int initiative = Integer.parseInt(organismData[2]);
                int x = Integer.parseInt(organismData[3]);
                int y = Integer.parseInt(organismData[4]);
                int age = Integer.parseInt(organismData[5]);
                boolean live = Boolean.parseBoolean(organismData[6]);

                Organism newOrganism = world.CreateAnimal(sign, strength, initiative, x, y, age, live);
                World.organism[x][y] = newOrganism;

                if (sign == 'G' || sign == 'B' || sign == 'H' || sign == 'M' || sign == 'g') {
                    World.getLineOfPlant().add(newOrganism);
                } else {
                    World.getLineOfOrganism().add(newOrganism);
                    Collections.sort(World.getLineOfOrganism(), new compareByInitiative());
                }
            }

            updateLabels(buttons);

        } catch (IOException e) {
            System.out.println("Nie udało się wczytać pliku.");
        }
    }


}
