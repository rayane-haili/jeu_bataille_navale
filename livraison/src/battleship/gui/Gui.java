package battleship.gui;
import battleship.modele.*;
import battleship.vue.*;
import battleship.util.*;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;

public class Gui extends JFrame{ 
   private final GameModel game ;
   private final ViewBattle vue ;
   public Gui(GameModel game){
     super("Bataille Navalle");
     this.game = game;
     this.vue  = new ViewBattle(game);
     Container cp = this.getContentPane();
     cp.setLayout(new BorderLayout());
     cp.add(vue, BorderLayout.CENTER);
     this.setSize(1720,800);
     this.setResizable(false);
     this.setVisible(true);
}
 
public static void main(String[] args) {
        Board boardHuman = new Board();
        Board boardBot = new Board();
        Computer human = new Computer("Alpha",boardHuman,boardBot);
        Computer bot = new Computer("bétha",boardBot,boardHuman);
        GameModel game = new GameModel(human,bot,new ArrayList<>());
        human.placeShip();
        bot.placeShip();
        game.startGame();
        new Gui(game);
}



}
