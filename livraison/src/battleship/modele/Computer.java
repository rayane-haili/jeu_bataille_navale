package battleship.modele;
import java.util.HashSet;
import java.util.Set;
import java.util.Random;

public class Computer extends Players {
    //private HashSet<Coordinate> choice;
    Set<Coordinate> alreadyShoot;
    public Computer(String name, Board myBoard, Board enemyBoard){
        super(name,myBoard,enemyBoard);
        this.alreadyShoot = new HashSet<>();
        
    }

    @Override
    public void placeShip(){
            ships.get(0).setCoordinates(new Coordinate(1,"F"),new Coordinate(2,"F"));
            ships.get(1).setCoordinates(new Coordinate(4,"H"),new Coordinate(4,"I"));
            ships.get(2).setCoordinates(new Coordinate(6,"B"),new Coordinate(6,"C"));
            ships.get(3).setCoordinates(new Coordinate(6,"G"),new Coordinate(7,"G"));
            ships.get(4).setCoordinates(new Coordinate(1,"B"),new Coordinate(1,"C"));
            for (int i = 0; i < 5; i++) {
    this.myBoard.placeShip(ships.get(i));
    System.out.println("Navire " + i + " placé sur " + ships.get(i).getCoordinates());
}

    // Verification locupation des cells
System.out.println("Cell (1, F) occupée ? " + myBoard.getCell(new Coordinate(1, "F")).getIsOccuped());
System.out.println("Cell (4, H) occupée ? " + myBoard.getCell(new Coordinate(4, "H")).getIsOccuped());
    }

    
    @Override
    public Coordinate coup(){
        Random rand = new Random();
        int ligne = rand.nextInt(10)+1;
        int c = rand.nextInt(10);
        String colonne = String.valueOf((char) ('A' + c));
        Coordinate target = new Coordinate(ligne,colonne);
        while(alreadyShoot.contains(target)){
            ligne = rand.nextInt(10)+1;
            c = rand.nextInt(10);
            colonne = String.valueOf((char) ('A' + c));
            target.setX(ligne);
            target.setY(colonne);
        }
        alreadyShoot.add(target);
        return target;



    }
    
}
