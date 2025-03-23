package battleship.modele.grid;

import java.util.List; 
import java.util.ArrayList;


public class Ship{

    private int length ;

    
    private boolean isSunk ;
    private List<Coordinate> coordinates ;
    // private List<Coordinate> toucher;

    //constructeur 
    public Ship(int length){
        this.coordinates = new ArrayList<>() ;  // new List<Coordinate>()
       
        this.length = length;
        this.isSunk = false ;
    }


    //fonction qui ajoute une coordones au navire 


public boolean setCoordinates(Coordinate head, Coordinate dir) {
    if(this.coordinates.size() != 0){
        this.coordinates.clear();
        this.coordinates = new ArrayList<>();
    }
    int headRow = head.getX();
    char headCol = head.getY().charAt(0);
    int dirRow = dir.getX();
    char dirCol = dir.getY().charAt(0);
    int row = dirRow- headRow;
    int column = dirCol - headCol;
    if(headRow >= 1 && headRow <= 10 && dirRow >= 1 && dirRow <= 10){
        if(headCol >= 65 && headCol <= 74 && dirCol >= 65 && dirCol <= 74){
            if(row == 0 ^ column == 0){
                if(Math.abs(row) == 1 ^ Math.abs(column) == 1){
                    coordinates.add(head);
                    coordinates.add(dir);
                    for (int i = 1; i < length-1; i++) {
                        int newRow = dirRow + i * row;
                        char newCol = (char) (dirCol + i * column);
                        System.out.println("row="+newRow+" col="+newCol);
                        if(newRow >= 1 && newRow <= 10 && newCol >= 65 && newCol <= 74){
                            coordinates.add(new Coordinate(newRow, String.valueOf(newCol)));
                        }
                        else{
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
    }
    return false;
}


    public  List<Coordinate> getCoordinates(){
        return this.coordinates;
    }
    public int getLength(){
        return this.length;
    }

    public void setLength(){
        this.length--;
    }


    public boolean checkSunk(){
       return this.length == 0;
    }

    








    

    



}