
package battleship.vue;

import battleship.modele.game.*;
import battleship.modele.grid.*;
import battleship.modele.player.*;
import battleship.modele.util.*;
import javax.swing.JPanel;
import java.awt.*;
import java.util.List;

/**
 * clasee ViewBattle est une classe qui implemente une vue sur notre modèle.
 * @param GameModel le modèle.
 * @param CELL_SIZE définit la taille d'une cellule de la grille.
 * @param  ESPACE_ENTRE_GRILLE définit la taille entre les deux grilles.
 */
public class ViewBattle extends JPanel implements EcouteurModele {
    private final GameModel game;
    private final int CELL_SIZE = 50;
    private final int ESPACE_ENTRE_GRILLE= 50;
    public ViewBattle(GameModel game){
        this.game = game;
        game.ajoutEcouteur(this);
        setPreferredSize(new Dimension(2 * 10 * CELL_SIZE + ESPACE_ENTRE_GRILLE, 10 * CELL_SIZE));
    }

@Override
/**
 * Méthode paintComponent permettant de dessiner les composants graphiques : ovales, labels des répère, la grille.
 */
public void paintComponent(Graphics g){
    super.paintComponent(g);
    //
    g.setFont(new Font("Arial",Font.BOLD,16));
    String[] colon = {"A","B","C","D","E","F","G","H","I","J"};
    String[] line = {"1","2","3","4","5","6","7","8","9","10"};
    for(int k=0; k<=9;k++){
        g.drawString(colon[k],(k)*CELL_SIZE+21+this.getWidth()/5,this.getHeight()/6);
        g.drawString(line[k],this.getWidth()/6,(k)*CELL_SIZE+21+this.getHeight()/5+10);
    }

    
    String[] colon2 = {"A","B","C","D","E","F","G","H","I","J"};
    String[] line2 = {"1","2","3","4","5","6","7","8","9","10"};
    for(int k=0; k<=9;k++){
        g.drawString(colon2[k],(k)*CELL_SIZE+40+this.getWidth()/2,this.getHeight()/6);
        g.drawString(line2[k],this.getWidth()/6+580,(k)*CELL_SIZE+21+this.getHeight()/5+10);
        
    }

    drawGrid(g,0,0,false);
    drawGrid(g,10 * CELL_SIZE + ESPACE_ENTRE_GRILLE,0,true);

    drawOval(g,getWidth() / 5, getHeight()/5 , false);
    drawOval(g,(getWidth() / 5 ) + 10 * CELL_SIZE + ESPACE_ENTRE_GRILLE , getHeight()/5 , true);
}

/**
 * Méthode drawGrid permettant de dessiner une grille en utilisant des rectangles de l'objet graphique.
 * @param g objet graphique permettant de dessiner dans le panel.
 * @param offsetX décallage par rapport à la largeur du panel.
 * @param offsetY décallage par rapport à la hauteur du panel.
 * @param isHuman booléen vérifiant si c'est le tour de l'humain afin d'activer ou désactiver le mouseListenner.
 */

public void drawGrid(Graphics g , int offsetX , int offsetY , boolean isHuman){
    Players p = isHuman ? game.getHuman() : game.getBot();
    for(int i=0;i<10;i++){
        for(int j =0;j<10;j++){
            int x = j * CELL_SIZE + offsetX ;
            int y = i * CELL_SIZE + offsetY;
            g.setColor(Color.LIGHT_GRAY);
            g.drawRect(x+this.getWidth()/5,y+this.getHeight()/5,CELL_SIZE,CELL_SIZE);

            Cell cell = p.getMyBoard().getCell(new Coordinate(i+1,String.valueOf((char)('A'+j))));
            
            if(cell.getIsShoot()){
                if(cell.getIsOccuped()){
                    g.setColor(Color.RED);
                }
                else{
                    g.setColor(Color.GREEN);
                }
                g.fillOval(x + CELL_SIZE / 4 + this.getWidth()/5, y + CELL_SIZE / 4 + this.getHeight()/5, CELL_SIZE / 2, CELL_SIZE / 2);
                g.setColor(Color.LIGHT_GRAY);
            }


        }
    }
    }
  /**
 * Méthode drawOval permet de dessiner un oval en utilisant Oval de l'objet graphique répresentant un tir.
 * @param g objet graphique permettant de dessiner dans le panel.
 * @param offsetX décallage par rapport à la largeur du panel.
 * @param offsetY décallage par rapport à la hauteur du panel.
 * @param isHuman booléen vérifiant si c'est le tour de l'humain afin d'activer ou desactiver le mouseListenner.
 */
  public void drawOval(Graphics g, int offsetX, int offsetY, boolean isHuman) {
    Players p = isHuman ? game.getHuman() : game.getBot();

    for (int k = 0; k < 5; k++) {

        if (isHuman  || !isHuman && p.getShip().get(k).checkSunk()) { // si c'est l'humain on affiche directement ces navires , pour le bot faut que ces navires soit ecouler d'abord 
            List<Coordinate> coord = p.getShip().get(k).getCoordinates();

            if (coord.size() != 0){
            int x = coord.get(0).getX() - 1;
            int y = coord.get(0).getY().charAt(0) - 'A';

            int x0 = coord.get(coord.size() - 1).getX();
            int y0 = (coord.get(coord.size() - 1).getY().charAt(0) - 'A') + 1;

            int x2 = Math.abs(x0 - x);
            int y2 = Math.abs(y0 - y);

            g.setColor(Color.BLACK);

            int ovalX, ovalY;
            if (x > x0) {
                ovalX = offsetX + CELL_SIZE * y0;
                ovalY = offsetY + CELL_SIZE * x0;
                g.drawOval(ovalX - CELL_SIZE, ovalY - CELL_SIZE, CELL_SIZE * y2, CELL_SIZE * x2 + 2 * CELL_SIZE);
            } else if (y > y0) {
                ovalX = offsetX + CELL_SIZE * y0;
                ovalY = offsetY + CELL_SIZE * x0;
                g.drawOval(ovalX - CELL_SIZE, ovalY - CELL_SIZE, CELL_SIZE * y2 + 2 * CELL_SIZE, CELL_SIZE * x2);
            } else {
                ovalX = offsetX + CELL_SIZE * y;
                ovalY = offsetY + CELL_SIZE * x;
                g.drawOval(ovalX, ovalY, CELL_SIZE * y2, CELL_SIZE * x2);
            }
            }
    }
}

}

@Override
/**
 * Méthode modeleMisAjour qui met à jour la vue.
 * @param source l'objet écouté.
 */
public  void modeleMisAjour(Object source){
        repaint();
}


}
