package battleship.modele.player;

import battleship.modele.grid.*;

import java.util.ArrayList;
import java.util.List;


public abstract class Players {
    protected String name;
    protected List<Ship> ships;
    protected Board myBoard;
    protected Board enemyBoard;

    public Players(String name, Board myBoard , Board enemyBoard){
        this.myBoard = myBoard;
        this.enemyBoard = enemyBoard;
        this.name = name;
        this.ships = new ArrayList<>();
        ships.add(new Ship(5));
        ships.add(new Ship(3));
        ships.add(new Ship(3));
        ships.add(new Ship(3));
        ships.add(new Ship(4));

    }

    public Board getMyBoard(){
        return this.myBoard;
    }

    public Board getEnnemyBoard(){
        return this.enemyBoard;
    }

    public boolean allSunk() {
        for(int i=0; i< ships.size();i++){
            if(ships.get(i).getLength() != 0){
                return false;
            }
        }
        return true;
    }
    public boolean Shoot(Coordinate targetCoord){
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

    @Override
    public String toString(){
        return this.name;
    }




    public List<Ship> getShip(){
        return this.ships;
    }

    
    public abstract boolean placeShip(int x1,String y1, int x2, String y2,int indice); 
    public abstract Coordinate coup();

}
