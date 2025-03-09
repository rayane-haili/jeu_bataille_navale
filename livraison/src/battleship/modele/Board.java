package battleship.modele;
import java.util.Random;
import java.util.List;

public class Board{

    private Cell[][] grid;

    public Board(){
        this.grid = new Cell[10][10];
        for(int i=0; i<10; i++){
            for(int j=0; j<10; j++){
                this.grid[i][j]= new Cell();
            }
        }
    }

    public void placeShip(Ship nav){
        List<Coordinate> listeDeCoordonnee= nav.getCoordinates();
        for(int i=0; i<listeDeCoordonnee.size(); i++){
            Coordinate coord = listeDeCoordonnee.get(i);
            this.getCell(coord).setIsOccuped(true);
        }

    }

    public Cell getCell(Coordinate coord){
        int n = coord.getX();
        String c = coord.getY();
        int j= Integer.parseInt(c) - 65;
        return grid[n][j];
    }

    public void displayBoard(){
        String chainePrincipale="";
        for(int i=0; i<10; i++){
            String chaineLigne="";
            for(int j=0; j<10; j++){
                Cell cible=grid[i][j];
                if(cible.getIsShoot()){
                    if(cible.getIsOccuped()){
                        chaineLigne= chaineLigne + "X";
                    }else{
                        chaineLigne= chaineLigne + "!";
                    }
                }else{
                    chaineLigne= chaineLigne + " ";
                }
            }
            chaineLigne= chaineLigne + "\n";
            chainePrincipale= chainePrincipale + chaineLigne;
        }
        chainePrincipale = chainePrincipale + "\n";
    }
}