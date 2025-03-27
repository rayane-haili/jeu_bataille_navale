package battleship.modele.player;

import battleship.modele.grid.*;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

/**
 * Classe Human représentant un joueur humain.
 */
public class Human extends Players {
    /**
     * Constructeur de la classe Human.
     * @param name chaine de caractère représentant le nom du joueur.
     * @param myBoard objet du type Board représentant le Board du joueur.
     * @param enemyBoard objet du type Board représentant le Board du joueur adverse.
     */
    public Human(String name, Board myBoard, Board enemyBoard){
        super(name,myBoard,enemyBoard);
    }
    
    /**
     * Méthode placeShip qui en fonction des coordonnées en paramètres, creer les coordonnées du bateau d'indice 'indice'.
     * @param x1 entier représentant la ligne de la tête du bateau.
     * @param y1 chaine de caractère représentant la colonne de la tête du bateau.
     * @param x2 entier représentant la ligne de la direction du bateau.
     * @param y2 chaine de caractère représentant la colonne de la direction du bateau.
     * @param indice entier représentant l'indice du bateau.
     */
    @Override
    public boolean placeShip(int x1, String y1, int x2, String y2,int indice){
        Coordinate head = new Coordinate(x1,y1);
        Coordinate direction = new Coordinate(x2,y2);
        boolean flag = ships.get(indice).setCoordinates(head,direction);
        return flag;
    }

    /**
     * Méthode coup remplacant le clique de la souris et est utilisé dans un terminal.
     */
    @Override
    public Coordinate coup() {
        int x; 
        String y;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Coordonnée de frappe mon commandant : Quelle ligne?");
            try {
                x = Integer.parseInt(scanner.next()); 
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide pour la ligne, veuillez entrer un nombre.");
                continue;
            }

            System.out.println("Coordonnée de frappe mon commandant : Quelle colonne?");
            y = scanner.next().toUpperCase();
            if (x > 0 && x <= 10 && y.length() == 1 && y.charAt(0) >= 'A' && y.charAt(0) <= 'J') {
                break;
            } else {
                System.out.println("Coordonnée invalide, entrez à nouveau.");
            }
        }
        return new Coordinate(x,y);
    }
}
