package battleship.modele;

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



    public boolean setCoordinate(Coordinate head ,Coordinate dir){


       int headRow = head.getX();
        String headCol = head.getY();

        int dirRow = dir.getX();
        String dirCol = dir.getY();




        if(headCol.length() != -1 || dirCol.length() !=-1){
            return false ;
        }

        char headColChar = headCol.charAt(0);
        char dirColChar = dirCol.charAt(0);



       
            int rowDiff = Math.abs( dirRow - headRow );
            int colDiff = Math.abs(headColChar - dirColChar);
            if((rowDiff > 1 || colDiff > 1 )|| (rowDiff == 1 && colDiff==1 )){
                return false ;
            }

           // determiner la direction 
            int rowStep = Integer.signum(dirRow - headRow);
            int colStep = Integer.signum(dirColChar - headColChar);

            
            int maxRow = 10;
            Character maxCol = 'J';

            int lastRow = headRow + (length - 1)* rowStep;

            char lastCol = (char ) (headColChar + (length -1 ) * colStep);

            if(lastRow < 1 || lastRow > maxRow || lastCol < 'A' || lastCol > maxCol ){
                return false ;
            }


            for(int i = 0 ; i < length; i++){

             int newRow = headRow + i * rowStep;
             char newCol = (char)(headColChar + i * colStep); 
             coordinates.add(new Coordinate(newRow,String.valueOf(newCol)));

            }
            

            return true ;
        }

        public  List<Coordinate> getCoordinates(){
            return this.coordinates;
        }

        public void setLength(){
            this.length--;
        }


        public boolean checkSunk(){
            return this.length == 0 ;
        }









    

    



}