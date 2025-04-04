package battleship.modele.game;

import battleship.modele.grid.*;
import battleship.modele.util.*;
import battleship.modele.player.*;
import java.util.List;
import java.util.Scanner;

/**
 * Classe GameModel représentant une partie de Bataille Navale.
 * @param gameOver booléen représentant la fin de la partie, vrai si finit, sinon false.
 * @param human objet de type Players représentant le joueur 1.
 * @param bot objet de type Players représentant le joueur 2.
 * @param currentPlayer représentant le joueur courrant.
 */
public class GameModel extends AbstractModeleEcoutable{
    private boolean gameOver;
    private Players human;
    private Players bot;
    private Players currentPlayer;

    /**
     * Constructeur de la classe GameModel.
     * @param human objet de type Players représentant le joueur 1.
     * @param bot objet de type Players représentant le joueur 2.
     * @param listener liste d'ecouteur du modèle.
     */
    public GameModel(Players human,Players bot,List<EcouteurModele> listener){
        super(listener);
        this.human = human;
        this.bot = bot;
        this.gameOver = false;
        this.currentPlayer = human;
    }

    /**
     * Méthode getHuman renvoie le joueur 1.
     */
    public Players getHuman(){
        return this.human;
    }

    /**
     * Méthode getHuman renvoie le joueur 2.
     */
    public Players getBot(){
        return this.bot;
    }

    /**
     * Accesseur de l'attribut currentPlayer.
     */
    public Players getCurentPlayer(){
        return this.currentPlayer;
    }

    /**
     * Méthode getWinner renvoie le joueur ayant gagné la partie.
     */
    public Players getWinner(){
        return currentPlayer;
    }

    /**
     * Modificateur de l'attribut currentPlayer.
     */
    public void setCurentPlayer(){
        fireChange();
        if(currentPlayer.equals(human)){
            currentPlayer = bot;
        } else {
            currentPlayer = human;
        }
    }

    /**
     * Modificateur de l'attribut gameOver.
     */
    public void setGameOver(){
        fireChange();
        this.gameOver = true;
    }

    /**
     * Méthode isGameOver met fin à la partie en cours.
     */
    public boolean isGameOver(){
        fireChange();
        return this.gameOver == true;

    }
}