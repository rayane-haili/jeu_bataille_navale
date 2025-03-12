package battleship.modele;
import java.util.Random;
import java.util.List;

public class Board{

    private MyArrayList<MyArrayList<Cell>> grid;

    public Board(){
        this.grid = new MyArrayList<>();
        for(int i=0; i<10; i++){
            MyArrayList<Cell> ligne= new MyArrayList<>();
            for(int j=0; j<10; j++){
                ligne.add(new Cell());
            }
            this.grid.add(ligne);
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
        return grid.get(n).get(j);
    }

    public void displayBoard(){
        MyArrayListIterator<MyArrayList<Cell>> myIter = new MyArrayListIterator<>(this.grid);
        AfficheurIterator.afficheElements(myIter);
    }
}
