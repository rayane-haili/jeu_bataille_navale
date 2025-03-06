package battleship.modele;

public class GameModel {
    private Board board;
    private List<Ship> ships;
    private boolean gameOver;

    public GameModel(Board board,List<Ship> ships,boolean gameOver){
        this.board = board;
        this.ships = ships;
        this.gameOver = gameOver;
    }

    public void startGame(){
        
        for(int i=0; i < ships.size();i++){
           
            ships.get(i).setCoordinate(head,direction);
            board.placeship(ships.get(i));
        }
        while(isGameOver() == false){
            
        }


    }

    public boolean fireShot(int x, String y){
        return board.getCell(x,y).setShoot(true) == true;

    }

    public boolean isGameOver(){
        return this.gameOver == true;

    }

    public Board getBoard(){
        return this.board;

    }

    public List<Ship>  getShips(){
        return this.ships;

    }


}