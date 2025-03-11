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
            this.getCell(coord).setHasShip(nav);

             System.out.println("Bateau placer sur " + coord + " ? " + this.getCell(coord).getIsOccuped());
        }

    }

    public Cell getCell(Coordinate coord){
        int n = coord.getX() -1;
        String c = coord.getY();
        int j = c.charAt(0) - 'A';
        return grid[n][j];
    }

    public void displayBoard(){
        String chainePrincipale="    A  B  C  D  E  F  G  H  I  J  \n";
        for(int i=0; i<10; i++){
            String chaineLigne= "";
            if(i == 9){
                chaineLigne= (i+1) + " ";
            }else{
                chaineLigne= (i+1) + "  ";
            }
            for(int j=0; j<10; j++){
                Cell cible=grid[i][j];
                if(cible.getIsShoot()){
                    if(cible.getIsOccuped()){
                        chaineLigne= chaineLigne + " X ";
                    }else{
                        chaineLigne= chaineLigne + " ! ";
                    }
                }else{
                    chaineLigne= chaineLigne + "   ";
                }
            }
            chaineLigne= chaineLigne + "\n";
            chainePrincipale= chainePrincipale + chaineLigne;
        }
        chainePrincipale = chainePrincipale + "\n";
        System.out.println(chainePrincipale);
    }
}
