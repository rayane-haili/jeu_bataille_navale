package battleship.modele.grid;

import battleship.modele.iterator.*;


//import battleship.modele.player.Players;
//import battleship.modele.player.Human;
//import battleship.modele.player.Computer;


import java.util.Random;
import java.util.List;

/**
 * Classe Board qui représente le plateau du joueur.
 * @param grid une matrice de cellule.
 */
public class Board{

    private MyArrayList<MyArrayList<Cell>> grid;

    /**
     * Constructeur de la classe Board.
     */
    public Board(){
        // Initialisation de la matrice.
        this.grid = new MyArrayList<>();
        for(int i=0; i<10; i++){
            // Initialisation des lignes.
            MyArrayList<Cell> ligne= new MyArrayList<>();
            for(int j=0; j<10; j++){
                // Ajout des cellules.
                ligne.add(new Cell());
            }
            // Ajout des lignes.
            this.grid.add(ligne);
        }
    }

    /**
     * Méthode placeShip qui modifie les cellules qui sont désormais occupées par un bateau. 
     * @param nav un objet de type Ship.
     */
    public void placeShip(Ship nav){
        List<Coordinate> listeDeCoordonnee= nav.getCoordinates();
        for(int i=0; i<listeDeCoordonnee.size(); i++){
            Coordinate coord = listeDeCoordonnee.get(i);
            this.getCell(coord).setIsOccuped(true);
            this.getCell(coord).setHasShip(nav);

             System.out.println("Bateau placer sur " + coord + " ? " + this.getCell(coord).getIsOccuped());
        }

    }

    /**
     * Méthode getCell qui renvoie une cellule à partir d'un objet Coordinate.
     * @param coord un objet de type Coordinate.
     */
    public Cell getCell(Coordinate coord){
        int n = coord.getX() -1;
        String c = coord.getY();
        int j = c.charAt(0) - 'A';
        return grid.get(n).get(j);
    }

    /**
     * Méthode displayBoard qui affiche un matrice dans le terminal.
     */
    public void displayBoard(){
        MyArrayListIterator<MyArrayList<Cell>> myIter = new MyArrayListIterator<>(this.grid);
        AfficheurIterator.afficheElements(myIter);
    }
}
