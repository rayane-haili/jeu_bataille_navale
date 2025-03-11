package battleship.modele;
import java.util.Scanner;

public class GameModel {
    private boolean gameOver;
    private Players human;
    private Players bot;
    private Players currentPlayer;

    public GameModel(Players human,Players bot){
        this.human = human;
        this.bot = bot;
        this.gameOver = false;
        this.currentPlayer = human;
    }

    public void startGame(){
        String winner = "";
        while(isGameOver() == false){
            Coordinate target = currentPlayer.coup();
            boolean flag = currentPlayer.Shoot(target);
            if(flag){
                fireShot(target.getX(),target.getY());
            } else {
                System.out.println("Vous avez déjà tiré sur cette cellule !");
            }
            Players ennemy = switchPlayer();
            gameOver = ennemy.allSunk();
            if(gameOver){
                winner = currentPlayer.toString();
                //ennemy.getMyBoard().displayBoard();
            }
            // 
            System.out.println("le plateau du joueur : "+currentPlayer.toString());
            currentPlayer.getMyBoard().displayBoard();
            currentPlayer = switchPlayer();

            
        }
        
        System.out.println("le gagnant est : "+winner);


    }
    public void fireShot(int x, String y){
        currentPlayer.getEnnemyBoard().getCell(new Coordinate(x,y)).setIsShoot(true);

    }


    public boolean isGameOver(){
        return this.gameOver == true;

    }

    public Players switchPlayer() {
        if(this.currentPlayer.equals(human)){
            return bot;
        } else {
            return human;
        }
    }

    public Players getWinner(){
        return currentPlayer;
    }
}