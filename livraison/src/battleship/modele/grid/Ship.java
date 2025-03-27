package battleship.modele.grid;

import java.util.List; 
import java.util.ArrayList;

/**
 * Classe Ship représentant un bateau.
 * @param coordinates liste de coordonnées.
 * @param length entier représentant la taille initiale du bateau et le nombre de cases non touchées.
 */
public class Ship{
    private int length ;
    private List<Coordinate> coordinates ;
    /**
     * Constructeur de la classe Ship.
     * @param length entier représentant la taille initiale du bateau et le nombre de cases non touchées.
     */
    public Ship(int length){
        this.coordinates = new ArrayList<>() ;
        this.length = length;
    }

    /**
     * Accesseur de l'attribut coordinates.
     */
    public  List<Coordinate> getCoordinates(){
        return this.coordinates;
    }

    /**
     * Accesseur de l'attribut length.
     */
    public int getLength(){
        return this.length;
    }

    /**
     * Modificateur de l'attribut length.
     */
    public void setLength(){
        this.length--;
    }

    /**
     * Méthode setCoordinates qui en fonction de deux coordonnées du bateau, déduit les autres et les ajoutes si elles sont correctes.
     * @param head Objet de type Coordinate représentant la tête du bateau.
     * @param dir Objet de type Coordinate représentant la direction du bateau.
     */
    public boolean setCoordinates(Coordinate head, Coordinate dir) {
        if(this.coordinates.size() != 0){
            this.coordinates.clear();
            this.coordinates = new ArrayList<>();
        }
        int headRow = head.getX();
        char headCol = head.getY().charAt(0);
        int dirRow = dir.getX();
        char dirCol = dir.getY().charAt(0);
        int row = dirRow- headRow;
        int column = dirCol - headCol;
        if(headRow >= 1 && headRow <= 10 && dirRow >= 1 && dirRow <= 10){
            if(headCol >= 65 && headCol <= 74 && dirCol >= 65 && dirCol <= 74){
                if(row == 0 ^ column == 0){
                    if(Math.abs(row) == 1 ^ Math.abs(column) == 1){
                        coordinates.add(head);
                        coordinates.add(dir);
                        for (int i = 1; i < length-1; i++) {
                            int newRow = dirRow + i * row;
                            char newCol = (char) (dirCol + i * column);
                            System.out.println("row="+newRow+" col="+newCol);
                            if(newRow >= 1 && newRow <= 10 && newCol >= 65 && newCol <= 74){
                                coordinates.add(new Coordinate(newRow, String.valueOf(newCol)));
                            }
                            else{
                                return false;
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Méthode checkSunk qui renvoie un booléen, vrai si le bateau est coulé, faux sinon.
     */
    public boolean checkSunk(){
       return this.length == 0;
    }

    








    

    



}