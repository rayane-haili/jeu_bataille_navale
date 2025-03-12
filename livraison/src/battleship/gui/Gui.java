package battleship.gui;
import battleship.modele.*;
import battleship.vue.*;
import battleship.util.*;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;


public class Gui extends JFrame{ 
   private final GameModel game ;
   private int i;
   private final ViewBattle vue ;
   private JLabel headLine;
   private JLabel headColumn;
   private JLabel directLine;
   private JLabel directColumn;
   private JTextField line;
   private JTextField col;
   private JTextField line2;
   private JTextField col2;
   private HashSet<Coordinate> set;
   public Gui(GameModel game){
     super("Bataille Navalle");
     this.set =  new HashSet<>();
     this.game = game;
     this.i = 0;
     this.vue  = new ViewBattle(game);
     Container cp = this.getContentPane();
     cp.setLayout(new BorderLayout());
     cp.add(vue, BorderLayout.CENTER);
     this.headLine =  new JLabel("ligne de tête (1-10)");
     this.line = new JTextField(10);
     this.headColumn =  new JLabel("colonne de tête (A-J)");
     this.col = new JTextField(10);
     this.directLine =  new JLabel("ligne de la direction (1-10)");
     this.line2 = new JTextField(10);
     this.directColumn =  new JLabel("colonne de la direction (A-J)");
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
     

     this.setSize(1720,800);
     this.setResizable(false);
     this.setVisible(true);
}
public void giveMeCoord(){
       int l = Integer.parseInt(line.getText());
       String c = col.getText();
       int l2 = Integer.parseInt(line2.getText());
       String c2 = col2.getText();
       //JOptionPane.showMessageDialog(this,i+1+"eme navire");
       boolean flag = this.game.getHuman().placeShip(l,c,l2,c2,i);
        JOptionPane.showMessageDialog(this,i+"eme navire");
       List<Coordinate> coord = this.game.getHuman().getShip().get(i).getCoordinates();
        if(flag) {
                     for(int j = 0; j< coord.size();j++){
                        if(set.contains(coord.get(j))){
                            flag = false;
                            break;
                        }
                    }
        }
        if(flag){
                    for(int j = 0; j< coord.size();j++){
                        set.add(coord.get(j));
                    }
                    this.i++;

        } else {
                return;
        }
       line.setText("");
       col.setText("");
       line2.setText("");
       col2.setText("");

      if (i == 5) {
        new Thread(() -> {
                game.getBot().placeShip(0, "", 0, "", 0);
                SwingUtilities.invokeLater(() -> game.startGame()); // Lancer startGame() dans l'EDT
        }).start();
}

       
}
 
public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        Board boardHuman = new Board();
        Board boardBot = new Board();
        Human human = new Human("Alpha", boardHuman, boardBot);
        Computer bot = new Computer("Bêta", boardBot, boardHuman);
        GameModel game = new GameModel(human, bot, new ArrayList<>());

        new Gui(game); // Lancer la fenêtre GUI dans le thread EDT // en suspens j'ai plus d'idée
    });
}



}
