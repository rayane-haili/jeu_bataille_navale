package battleship.modele;

import java.util.ArrayList;

public class Launcher {
    public static void main(String[] args) {
        Board boardHuman = new Board();
        Board boardBot = new Board();
        Computer human = new Computer("Alpha",boardHuman,boardBot);
        Computer bot = new Computer("bétha",boardBot,boardHuman);
        GameModel game = new GameModel(human,bot, new ArrayList<>());
        human.placeShip();
        bot.placeShip();
        game.startGame();
    }
}
