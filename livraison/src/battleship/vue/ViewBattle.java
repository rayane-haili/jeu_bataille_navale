
package battleship.vue;
import java.awt.event.*;
import battleship.util.EcouteurModele;
import battleship.modele.*;
import javax.swing.JPanel;
import java.awt.*;


public class ViewBattle extends JPanel implements EcouteurModele {
    private final GameModel game;
    private final int CELL_SIZE = 50;
    private final int ESPACE_ENTRE_GRILLE= 50;
    public ViewBattle(GameModel game){
        this.game = game;
        game.ajoutEcouteur(this);
        setPreferredSize(new Dimension(2 * 10 * CELL_SIZE + ESPACE_ENTRE_GRILLE, 10 * CELL_SIZE));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // Calculer la cellule où la souris a été cliquée
                int x = e.getX();
                int y = e.getY();
                if (x < (10 * CELL_SIZE) && y < (10 * CELL_SIZE)) {
                    int col = x / CELL_SIZE;
                    int row = y / CELL_SIZE;
                    game.getHuman().Shoot(new Coordinate(row+1,String.valueOf((char) ('A' + col))));
                }

            }
        });
    }

@Override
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
    //bot
    for(int i=0;i<10;i++){
        for(int j =0;j<10;j++){
            int x = j * CELL_SIZE ;
            int y = i * CELL_SIZE;
            g.setColor(Color.LIGHT_GRAY);
            g.drawRect(x+this.getWidth()/5,y+this.getHeight()/5,CELL_SIZE,CELL_SIZE);

            Cell cell = game.getBot().getMyBoard().getCell(new Coordinate(i+1,String.valueOf((char)('A'+j))));
            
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
    //Human
     g.setFont(new Font("Arial",Font.BOLD,16));
    String[] colon2 = {"A","B","C","D","E","F","G","H","I","J"};
    String[] line2 = {"1","2","3","4","5","6","7","8","9","10"};
    for(int k=0; k<=9;k++){
        g.drawString(colon2[k],(k)*CELL_SIZE+40+this.getWidth()/2,this.getHeight()/6);
        g.drawString(line2[k],this.getWidth()/6+580,(k)*CELL_SIZE+21+this.getHeight()/5+10);
        
    }
    for(int i=0;i<10;i++){
        for(int j =0;j<10;j++){
            int x = j * CELL_SIZE + 10 * CELL_SIZE + ESPACE_ENTRE_GRILLE;
            int y = i * CELL_SIZE;
            g.setColor(Color.LIGHT_GRAY);
            g.drawRect(x+this.getWidth()/5,y+this.getHeight()/5,CELL_SIZE,CELL_SIZE);

              Cell cell = game.getHuman().getMyBoard().getCell(new Coordinate(i+1,String.valueOf((char)('A'+j))));
            
            if(cell.getIsShoot()){
                if(cell.getIsOccuped()){
                    g.setColor(Color.RED);
                }
                else{
                    g.setColor(Color.GREEN);
                }
                g.fillOval(x + CELL_SIZE / 4 + +this.getWidth()/5, y + CELL_SIZE / 4 +this.getHeight()/5, CELL_SIZE / 2, CELL_SIZE / 2);
                g.setColor(Color.LIGHT_GRAY);
            }



        }
    } 
}
@Override
public  void modeleMisAjour(Object source ){
        repaint();
}


}
