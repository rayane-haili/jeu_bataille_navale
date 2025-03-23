package battleship.modele.grid;

import battleship.modele.util.*;
import battleship.modele.player.*;


import java.util.List;
import java.util.Scanner;
//import battleship.util.AbstractModeleEcoutable;
//import battleship.util.EcouteurModele;

public class GameModel extends AbstractModeleEcoutable{
    private boolean gameOver;
    private Players human;
    private Players bot;
    private Players currentPlayer;

    public GameModel(Players human,Players bot,List<EcouteurModele> listener){
        super(listener);
        this.human = human;
        this.bot = bot;
        this.gameOver = false;
        this.currentPlayer = human;
    }

    public boolean isGameOver(){
        fireChange();
        return this.gameOver == true;

    }


    public Players getWinner(){
        return currentPlayer;
    }


    public Players getHuman(){
        return this.human;
    }


    public Players getBot(){
        return this.bot;
    }

    public void setGameOver(){
        fireChange();
        this.gameOver = true;}

    public Players getCurentPlayer(){
        return this.currentPlayer;
    }

    public void setCurentPlayer(){
        fireChange();
        if(currentPlayer.equals(human)){
            currentPlayer = bot;
        } else {
            currentPlayer = human;
        }
    }


}