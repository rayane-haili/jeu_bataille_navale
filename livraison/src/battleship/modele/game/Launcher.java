package battleship.modele.game;

import battleship.modele.grid.*;
import battleship.modele.iterator.*;
import battleship.modele.player.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;

/**
 * Classe Laucheur, l'orchestreur de jeu dans sa version terminal.
 */
public class Launcher {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Players ennemy;
        HashSet<Coordinate> set = new HashSet<>();
        Board boardHuman = new Board();
        Board boardBot = new Board();
        Human human = new Human("Alpha",boardHuman,boardBot);
        Computer bot = new Computer("bétha",boardBot,boardHuman);
        GameModel game = new GameModel(human,bot,new ArrayList<>());
        int i = 0;
        while(i < 5){
            System.out.println("Entrer la ligne de la tete du navire");
            int x1 = Integer.parseInt(scanner.next());
            System.out.println("Entrer la colonne de la tete du navire");
            String y1 = scanner.next();
            System.out.println("Entrer la ligne de la direction du navire");
            int x2 = Integer.parseInt(scanner.next());
            System.out.println("Entrer la colonne de la direction du navire");
            String y2 = scanner.next();
            boolean flag = human.placeShip(x1,y1,x2,y2,i);
            List<Coordinate> coord = human.getShip().get(i).getCoordinates();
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
                    i++;

            }

        }
        bot.placeShip(0,"",0,"",0);
        String winner = "";
        Players currentPlayer = human;
        while(game.isGameOver() == false){
            Coordinate target = currentPlayer.coup();
            boolean flag = currentPlayer.shoot(target);
            if(!flag){
                System.out.println("Vous avez déjà tiré sur cette cellule !");
            }
            if(currentPlayer.equals(human)){
               ennemy = bot;
            } else {
               ennemy = human;
            }
            
            boolean gameOver = ennemy.allSunk();
            if(gameOver){
                game.setGameOver();
                winner = currentPlayer.toString();
                //ennemy.getMyBoard().displayBoard();
            }
            // 
            System.out.println("le plateau du joueur : "+currentPlayer.toString());
            currentPlayer.getMyBoard().displayBoard();
            currentPlayer = ennemy;


            
        }
        
        
        System.out.println("le gagnant est : "+winner);
    }
   
}
