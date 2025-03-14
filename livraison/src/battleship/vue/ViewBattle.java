
package battleship.vue;
import battleship.util.EcouteurModele;
import battleship.modele.*;
import javax.swing.JPanel;
import java.awt.*;
import java.util.List;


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
    /*for(int k=0; k<5;k++){
        if(game.getBot().getShip().get(k).checkSunk() == true){
            List<Coordinate> coord = this.game.getHuman().getShip().get(k).getCoordinates();
            int x1 = coord.get(0).getX()* CELL_SIZE;
            int x2 = coord.get(coord.size()-1).getX()* CELL_SIZE;
            int y1 = (coord.get(0).getY().charAt(0) - 'A') + 1* CELL_SIZE;
            int y2 = (coord.get(coord.size() - 1).getY().charAt(0) - 'A') + 1* CELL_SIZE;
            int x = Math.min(x1,x2);
            int y = Math.min(y1,y2);
            int width = Math.abs(x2-x1);
            int height = Math.abs(y2-y1);
            g.setColor(Color.RED);
            g.drawOval(x,y,width,height);





        }
    } */
}
@Override
public  void modeleMisAjour(Object source ){
        repaint();
}


}
