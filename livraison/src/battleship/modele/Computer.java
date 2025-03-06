package battleship.modele;

import java.util.HashSet;

public class Computer extends Players {
    //private HashSet<Coordinate> choice;
    public Computer(String name, Board myBoard, Board enemyBoard){
        super(name,myBoard,enemyBoard);
        
    }

    @Override
    public void placeShip(){
            ships.get(0).setCoordinate(new Coordinate(1,"F"),new Coordinate(2,"F"));
            ships.get(1).setCoordinate(new Coordinate(4,"H"),new Coordinate(4,"I"));
            ships.get(2).setCoordinate(new Coordinate(6,"B"),new Coordinate(6,"C"));
            ships.get(3).setCoordinate(new Coordinate(6,"g"),new Coordinate(7,"G"));
            ships.get(4).setCoordinate(new Coordinate(1,"B"),new Coordinate(1,"C"));
        }
    }
    
}
