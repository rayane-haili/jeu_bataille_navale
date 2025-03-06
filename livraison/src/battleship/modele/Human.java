package battleship.modele;
import java.util.Scanner;
import java.util.HashSet;

public class Human extends Players {

    public Human(String name, Board myBoard, Board enemyBoard){
        super(name,myBoard,enemyBoard);
    }
    
    @Override
    public void placeShip(){
        Scanner scanner = new Scanner(System.in);
        HashSet<Coordinate> set = new HashSet<>();
        for(int i=0; i< this.getMyBoard().size();i++){
            boolean flag = false;
            while(!flag){
                System.out.println("Entrer la ligne de la tete du navire");
                int x1 = Integer.parseInt(scanner.next());
                System.out.println("Entrer la colonne de la tete du navire");
                String y1 = scanner.next();
                System.out.println("Entrer la ligne de la direction du navire");
                int x2 = Integer.parseInt(scanner.next());
                System.out.println("Entrer la colonne de la direction du navire");
                String y2 = scanner.next();
                Coordinate head = new Coordinate(x1,y1);
                Coordinate direction = new Coordinate(x2,y2);
                flag = ships.get(i).setCoordinate(head,direction);
                List<Coordinate> coord = ships.get(i).getCoordinate();
                if(flag) {
                    for(int j = 0; j< coord.size();j++){
                        if(set.contains(coord.get(j))){
                            flag = false;
                            break;
                        }
                    }
                }
                if(flag){
                    for(int j = 0; j< coord.size();j++){
                        set.add(coord.get(j));
                    }

                }
            }
            this.myBoard.placeShip(ships.get(i));
        }
    }
}
