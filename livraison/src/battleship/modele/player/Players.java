package battleship.modele.player;

import battleship.modele.grid.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstraite Players représentant tout type de joueur.
 * @param name chaine de caractère représentant le nom du joueur.
 * @param ships une liste de bateaux appartenant au joueur.
 * @param myBoard objet du type Board représentant le Board du joueur.
 * @param enemyBoard objet du type Board représentant le Board du joueur adverse.
 */
public abstract class Players {
    protected String name;
    protected List<Ship> ships;
    protected Board myBoard;
    protected Board enemyBoard;
    /**
     * Constructeur de la classe abstraite Players.
     * @param name chaine de caractère représentant le nom du bot.
     * @param myBoard objet du type Board représentant le Board du bot.
     * @param enemyBoard objet du type Board représentant le Board du joueur adverse.
     */
    public Players(String name, Board myBoard , Board enemyBoard){
        this.myBoard = myBoard;
        this.enemyBoard = enemyBoard;
        this.name = name;
        this.ships = new ArrayList<>();
        ships.add(new Ship(5));
        ships.add(new Ship(3));
        ships.add(new Ship(2));
        ships.add(new Ship(3));
        ships.add(new Ship(4));

    }

    /**
     * Accesseur de l'attribut ships.
     */
    public List<Ship> getShip(){
        return this.ships;
    }

    /**
     * Accesseur de l'attribut myBoard.
     */
    public Board getMyBoard(){
        return this.myBoard;
    }

    /**
     * Accesseur de l'attribut myEnemyBoard.
     */
    public Board getEnnemyBoard(){
        return this.enemyBoard;
    }

    /**
     * Méthode allSunk qui renvoie un booléen, vrai si tout les bateaux sont coulés, sinon false.
     */
    public boolean allSunk() {
        for(int i=0; i< ships.size();i++){
            if(ships.get(i).getLength() != 0){
                return false;
            }
        }
        return true;
    }

    /**
     * Méthode shoot qui met à jour la cellule en paramètre.
     * @param targetCoord objet de type Cell, la coordonnées touchée.
     */
    public boolean shoot(Coordinate targetCoord){
        Cell target = this.getEnnemyBoard().getCell(targetCoord);
        if(!target.getIsShoot()){
            if(target.getIsOccuped()){
                Ship nav = target.getHasShip();
                nav.setLength();
            }
            target.setIsShoot(true);
            return true;
        }
        return false;
    }

    /**
     * Redéfinition de la méthode toString affichant le nom du joueur.
     */
    @Override
    public String toString(){
        return this.name;
    }

    
    public abstract boolean placeShip(int x1,String y1, int x2, String y2,int indice); 
    public abstract Coordinate coup();

}
