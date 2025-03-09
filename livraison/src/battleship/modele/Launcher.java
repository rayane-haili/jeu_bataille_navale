package battleship.modele;

public class Launcher {
    public static void main(String[] args) {
        Board boardHuman = new Board();
        Board boardBot = new Board();
        Human human = new Human("human",boardHuman,boardBot);
        Computer bot = new Computer("bot",boardBot,boardHuman);
        GameModel game = new GameModel(human,bot);
        human.placeShip();
        bot.placeShip();
        game.startGame();
    }
}