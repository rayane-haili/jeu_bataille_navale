package battleship.modele;
import java.util.HashSet;
import java.util.Set;
import java.util.Random;
import java.util.List;
import java.util.ArrayList;


public class Computer extends Players {
    //private HashSet<Coordinate> choice;
    Set<Coordinate> alreadyShoot;
    List<List<Coordinate>> configuration;
    public Computer(String name, Board myBoard, Board enemyBoard){
        super(name,myBoard,enemyBoard);
        this.alreadyShoot = new HashSet<>();
        this.configuration = new ArrayList<>();
             /**  choix1 -------------------------------*/
            List<Coordinate> choice1 = new ArrayList<>();
            choice1.add(new Coordinate(1,"E"));
            choice1.add(new Coordinate(1,"D"));
            choice1.add(new Coordinate(3,"F"));
            choice1.add(new Coordinate(4,"F"));
            choice1.add(new Coordinate(6,"J"));
            choice1.add(new Coordinate(7,"J"));
            choice1.add(new Coordinate(8,"B"));
            choice1.add(new Coordinate(8,"C"));
            choice1.add(new Coordinate(10,"E"));
            choice1.add(new Coordinate(9,"E"));
            /**choix2-------------------------------------*/
            List<Coordinate> choice2 = new ArrayList<>();
            choice2.add(new Coordinate(1,"C"));
            choice2.add(new Coordinate(1,"D"));
            choice2.add(new Coordinate(4,"H"));
            choice2.add(new Coordinate(5,"H"));
            choice2.add(new Coordinate(7,"B"));
            choice2.add(new Coordinate(7,"C"));
            choice2.add(new Coordinate(6,"F"));
            choice2.add(new Coordinate(7,"F"));
            choice2.add(new Coordinate(9,"D"));
            choice2.add(new Coordinate(9,"E"));
            /**choix3-------------------------------------*/
            List<Coordinate> choice3 = new ArrayList<>();
            choice3.add(new Coordinate(2,"D"));
            choice3.add(new Coordinate(2,"E"));
            choice3.add(new Coordinate(3,"A"));
            choice3.add(new Coordinate(4,"A"));
            choice3.add(new Coordinate(5,"H"));
            choice3.add(new Coordinate(5,"I"));
            choice3.add(new Coordinate(8,"E"));
            choice3.add(new Coordinate(9,"E"));
            choice3.add(new Coordinate(6,"G"));
            choice3.add(new Coordinate(6,"H"));
            /**choix4-------------------------------------*/
            List<Coordinate> choice4 = new ArrayList<>();
            choice4.add(new Coordinate(1,"F"));
            choice4.add(new Coordinate(2,"F"));
            choice4.add(new Coordinate(4,"B"));
            choice4.add(new Coordinate(4,"C"));
            choice4.add(new Coordinate(7,"E"));
            choice4.add(new Coordinate(8,"E"));
            choice4.add(new Coordinate(6,"J"));
            choice4.add(new Coordinate(7,"J"));
            choice4.add(new Coordinate(9,"A"));
            choice4.add(new Coordinate(8,"A"));
            /**choix5-------------------------------------*/
            List<Coordinate> choice5 = new ArrayList<>();
            choice5.add(new Coordinate(1,"B"));
            choice5.add(new Coordinate(3,"B"));
            choice5.add(new Coordinate(6,"A"));
            choice5.add(new Coordinate(6,"B"));
            choice5.add(new Coordinate(3,"E"));
            choice5.add(new Coordinate(4,"E"));
            choice5.add(new Coordinate(8,"G"));
            choice5.add(new Coordinate(8,"H"));
            choice5.add(new Coordinate(9,"D"));
            choice5.add(new Coordinate(8,"D"));
            configuration.add(choice1);
            configuration.add(choice2);
            configuration.add(choice3);
            configuration.add(choice4);
            configuration.add(choice5);

        
    }

    @Override
    public boolean placeShip(int x1,String y1, int x2, String y2,int z){
        Random random = new Random();
        int indexAlea = 0;//random.nextInt(configuration.size());
        List<Coordinate> flote = configuration.get(indexAlea);
        int i = 0;
        for (int k = 0; k < flote.size() - 1; k += 2) {
                ships.get(i).setCoordinates(flote.get(k), flote.get(k + 1));
                i++;
        }

        for (int j = 0; j < 5; j++) {
        this.myBoard.placeShip(ships.get(j));
        System.out.println("Navire " + j + " placé sur " + ships.get(j).getCoordinates());
        }

        // Verification locupation des cells
        System.out.println("Cell (1, F) occupée ? " + myBoard.getCell(new Coordinate(1, "F")).getIsOccuped());
        System.out.println("Cell (4, H) occupée ? " + myBoard.getCell(new Coordinate(4, "H")).getIsOccuped());
        return true;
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
