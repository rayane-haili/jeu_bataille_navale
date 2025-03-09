package battleship.modele;
import java.util.Objects;
public class Coordinate {

    private int x ;
    private String y ;


    //constructeur 
    public Coordinate(int x , String y){
        this.x=x;
        this.y=y;
    }


    //getters et setters
    public int getX(){
        return this.x;
    }


    public String getY(){
        return this.y;
    }
    //setters et setters
    public void setX(int x){
        this.x = x;
    }


    public void setY(String y){
        this.y = y;
    }

    // redefinition de equals à cause de contains dans Computer
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Coordinate other = (Coordinate) obj;
        return this.x == other.x && this.y.equals(other.y);
    }
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }



    /* 
    @Override
    public boolean 
*/


@Override
public String toString() {
    return "(" + x + ", " + y + ")";
}

    
}
