package battleship.modele.grid;

import java.util.Objects;

/**
 * Classe Coordinate représentant des coordonnées.
 * @param x entier représentant la ligne.
 * @param y chaine de caractère représentant la colonne.
 */
public class Coordinate {
    private int x ;
    private String y ;
    /**
     * Constructeur de la classe Cordinate.
     * @param x entier représentant la ligne.
     * @param y chaine de caractère représentant la colonne.
     */
    public Coordinate(int x , String y){
        this.x=x;
        this.y=y;
    }

    /**
     * Accesseur de l'attribut x.
     */
    public int getX(){
        return this.x;
    }

    /**
     * Accesseur de l'attribut y.
     */
    public String getY(){
        return this.y;
    }

    /**
     * Modificateur de l'attribut x.
     * @param x entier représentant la ligne.
     */
    public void setX(int x){
        this.x = x;
    }

    /**
     * Modificateur de l'attribut y.
     * @param y chaine de caractère représentant la colonne.
     */
    public void setY(String y){
        this.y = y;
    }

    /**
     * Méthode equals qui vérifie l'égalité entre l'objet actuel et l'objet donné en paramétre en fonction des arguments.
     * @param obj objet de type Object.
     */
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

    /**
     * Méthode hashCode qui redéfinie le code de hashage.
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    /**
     * Méthode toString renvoie une chaine de caractère représentant les coordonées.
     */
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
