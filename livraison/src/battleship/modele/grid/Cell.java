package battleship.modele.grid;

/**
 * Classe Cell représentant une cellule.
 * @param isOccuped booléen représentant l'occupation de la cellule par un bateau.
 * @param hasShip objet de type Ship représentant le bateau si la case est occupée.
 * @param isShoot booléen représentant l'état de la cellule, touchée ou non.
 */
public class Cell{
    private boolean isOccuped;
    private Ship hasShip;
    private boolean isShoot;
    /** 
     * Constructeur de la clasee Cell.
     */
    public Cell(){
        this.isOccuped = false;
        this.hasShip = null;
        this.isShoot = false;
    }

    /**
     * Méthode toString qui renvoie une chaine de caractere représentant la cellule.
     */
    @Override
    public String toString(){
        if(this.getIsShoot()){
            if(this.getIsOccuped()){
                return " X ";
            }else{
                return " ! ";
            }
        }else{
            return "   ";
        }
    }

    /**
     * Accesseur de l'attribut isOccuped.
     */
    public boolean getIsOccuped(){
        return this.isOccuped;
    }

    /**
     * Accesseur de l'attribut hasShip.
     */
    public Ship getHasShip(){
        return this.hasShip;
    }

    /**
     * Accesseur de l'attribut isShoot.
     */
    public boolean getIsShoot(){
        return this.isShoot;
    }

    /**
     * Modificateur de l'attribut isOccuped.
     * @param b booléen représentant l'occupation de la cellule par un bateau.
     */
    public void setIsOccuped(boolean b){
        this.isOccuped = b;
    }

    /**
     * Modificateur de l'attribut hasShip.
     * @param ship objet de type Ship, bateau affilié à la cellule.
     */
    public void setHasShip(Ship ship){
        this.hasShip = ship;
    }

    /**
     * Modificateur de l'attribut isShoot.
     * @param shoot booléen représentant l'état de la cellule, touchée ou non.
     */
    public void setIsShoot(boolean shoot) {
          this.isShoot = shoot;       
    }

    /**
     * Méthode clearCell réinitialisant une cellule. 
     */
    public void clearCell(){
        this.isOccuped = false;
        this.hasShip = null;
        this.isShoot = false;
    }


}