package battleship.modele;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;


public class Human extends Players {

    public Human(String name, Board myBoard, Board enemyBoard){
        super(name,myBoard,enemyBoard);
    }
    
    @Override
    public boolean placeShip(int x1, String y1, int x2, String y2,int indice){

        Coordinate head = new Coordinate(x1,y1);
        Coordinate direction = new Coordinate(x2,y2);
        boolean flag = ships.get(indice).setCoordinates(head,direction);
        if(flag){
            this.myBoard.placeShip(ships.get(indice));
            return true;

        }
        return false;
    }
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
