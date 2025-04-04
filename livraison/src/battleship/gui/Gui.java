package battleship.gui;

import battleship.modele.game.*;
import battleship.modele.grid.*;
import battleship.modele.player.*;
import battleship.vue.*;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
/**
 * Classe Gui qui joue le role de Vue-Controleur.
 * @param game le modèle sur lequel on agit.
 * @param shipCount le nombre de navire de chaque joueur.
 * @param vue  la vue sur le modèle.
 * @param target    Coordonnée de tir.
 * @param headLine,headColumn    label indiquant la zone  pour entrer l'abscisse de la tête du navire.
 * @param directLine,directColumn   label indiquant la zone  pour entrer l'ordonnée de la tête du navire.
 * @param line,col zone de texte permettant de récupérer les coordonnées de la ligne et la colonne de la tête du navire.
 * @param line2,col2 zone de texte permettant de récupérer les coordonnées de la ligne et la colonne de la direction du navire.
 * @param set l'ensemble des cellules déjà touchées.
 * @param CELL_SIZE la taille de la cellule.
 * @param isHumanTurn vérifie si c'est le tour de l'humain.
 * @param offsetXBot  décallage de la grille du bot par rapport à la largeur de l'écran.
 * @param offsetYBot  décallage de la grillr du bot par rapport à la hauteur de l'écran.
 * @param offsetXHuman décallage de la grille de l'humain par rapport à la largeur de l'écran.
 * @param offsetYHuman décallage de la grille de l'humain par rapport à la hauteur de l'écran.
 */
public class Gui extends JFrame {
    private final GameModel game;
    private int shipCount;
    private ViewBattle vue;
    private Coordinate target;
    private JLabel headLine;
    private JLabel headColumn;
    private JLabel directLine;
    private JLabel directColumn;
    private JTextField line;
    private JTextField col;
    private JTextField line2;
    private JTextField col2;
    private HashSet<Coordinate> set;
    private final int CELL_SIZE = 50;
    private boolean isHumanTurn = false;
    private int offsetXBot; 
    private int offsetYBot; 
    private int offsetXHuman; 
    private int offsetYHuman;

    public Gui(GameModel game) {
        super("Bataille Navale");
        this.set = new HashSet<>();
        this.game = game;
        this.shipCount = 0;
        this.vue = new ViewBattle(game);
        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(vue, BorderLayout.CENTER);

        // Initialisation des composants graphiques
        this.headLine = new JLabel("ligne de tête (1-10)");
        this.line = new JTextField(10);
        this.headColumn = new JLabel("colonne de tête (A-J)");
        this.col = new JTextField(10);
        this.directLine = new JLabel("ligne de la direction (1-10)");
        this.line2 = new JTextField(10);
        this.directColumn = new JLabel("colonne de la direction (A-J)");
        this.col2 = new JTextField(10);

        JPanel humanCoord = new JPanel();
        JButton valider = new JButton("Valider");
        valider.addActionListener(e -> giveMeCoord());
        humanCoord.add(headLine);
        humanCoord.add(line);
        humanCoord.add(headColumn);
        humanCoord.add(col);
        humanCoord.add(directLine);
        humanCoord.add(line2);
        humanCoord.add(directColumn);
        humanCoord.add(col2);
        humanCoord.add(valider);
        cp.add(humanCoord, BorderLayout.SOUTH);

        this.setSize(1720, 800);
        this.setResizable(false);
        this.setVisible(true);

        // Calculer les décalages des grilles J'AI FAIS CECI A CAUSE DU DECALLAGE DE LA GRILLE SIGNE ANOUAR
        offsetXBot = vue.getWidth() / 5;
        offsetYBot = vue.getHeight() / 5;
    }
    /**
     * Méthode giveMeCoord joue le rôle de l'orchestreur du jeu : récupère les coordonnées des navires de l'humain, lance la partie,  change les joueurs, récupère les coups des joueurs
     */
    public void giveMeCoord() {
        int l = Integer.parseInt(line.getText());
        String c = col.getText();
        int l2 = Integer.parseInt(line2.getText());
        String c2 = col2.getText();
        boolean flag = this.game.getHuman().placeShip(l, c, l2, c2, shipCount);
        List<Coordinate> coord = this.game.getHuman().getShip().get(shipCount).getCoordinates();
        if (flag) {
            for (Coordinate co : coord) {
                if (set.contains(co)) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                for (Coordinate co : coord) {
                    set.add(co);
                    // Ajout du Bateau dans la grille.
                    this.game.getHuman().getMyBoard().placeShip(this.game.getHuman().getShip().get(shipCount));
                }
            }            

        }
        if(!flag){
            JOptionPane.showMessageDialog(this, "Placement invalide. Réessayer...");
            return;
        }
        if(shipCount < 5){
            JOptionPane.showMessageDialog(this, "navire placé "+(shipCount+1)+"/5");
            shipCount++;
        }
        if (shipCount == 5) {
            System.out.println("demarrage du jeu");
            // Tous les navires sont placés, démarrer le jeu
            game.getBot().placeShip(0, "", 0, "", 0);
            isHumanTurn = true;
            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    if (isHumanTurn) {
                        int x = e.getX();
                        int y = e.getY();

                       
                        if (x >= offsetXBot && x < offsetXBot + 20 * CELL_SIZE &&
                            y >= offsetYBot && y < offsetYBot + 20 * CELL_SIZE) {
                            int colIndex = (x - offsetXBot) / CELL_SIZE;
                            int rowIndex = (y - offsetYBot) / CELL_SIZE-1;
                            target = new Coordinate(rowIndex + 1, String.valueOf((char) ('A' + colIndex)));
                            boolean hit = game.getHuman().shoot(target);
                            isHumanTurn = false; 
                            botTurn(); 
                           
                        }
                    }
                }
            });
        }
        line.setText("");
        col.setText("");
        line2.setText("");
        col2.setText("");
    }
    /**
     * Méthode botTurn permettant de faire jouer le bot et annonce un gagnant si une des flottes est coulées.
     */
    private void botTurn() {
        if (!game.isGameOver()) {
            target = game.getBot().coup();
            boolean hit = game.getBot().shoot(target);

            if (game.getHuman().allSunk()) {
                JOptionPane.showMessageDialog(this, "Le gagnant est " + game.getBot().toString());
                game.setGameOver();
                return;
            } else if(game.getBot().allSunk()){
                JOptionPane.showMessageDialog(this, "Le gagnant est " + game.getHuman().toString());
                game.setGameOver();
                return;
                 
            } else {
                isHumanTurn = true;
            }
        }
    }
    /**
     * Méthode main qui permet d'assembler toutes les classes et fait une partie.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Board boardHuman = new Board();
            Board boardBot = new Board();
            Human human = new Human("humain", boardHuman, boardBot);
            SmartBot bot = new SmartBot("bot", boardBot, boardHuman);
            GameModel game = new GameModel(human, bot, new ArrayList<>());
            new Gui(game);
            //new Gui(game);
        });
    }
}
