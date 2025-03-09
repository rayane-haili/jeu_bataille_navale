package battleship.modele;
import java.util.Scanner;
import java.util.HashSet;
import java.util.List;

public class Human extends Players {

    public Human(String name, Board myBoard, Board enemyBoard){
        super(name,myBoard,enemyBoard);
    }
    
    @Override
    public void placeShip(){
        Scanner scanner = new Scanner(System.in);
        HashSet<Coordinate> set = new HashSet<>();
        for(int i=0; i<2;i++){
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
                flag = ships.get(i).setCoordinates(head,direction);
                System.out.println(flag);
                List<Coordinate> coord = ships.get(i).getCoordinates();
               /* if(!flag){
                    System.out.println("Les coordonnées entrées sont incorrectes");
                }*/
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
