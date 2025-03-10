package battleship.modele;

public class Launcher {
    public static void main(String[] args) {
        Board boardHuman = new Board();
        Board boardBot = new Board();
        Computer human = new Computer("Alpha",boardHuman,boardBot);
        Computer bot = new Computer("bétha",boardBot,boardHuman);
        GameModel game = new GameModel(human,bot);
        human.placeShip();
        bot.placeShip();
        game.startGame();
    }
}