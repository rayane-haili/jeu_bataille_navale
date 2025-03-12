package battleship.modele;

public class Cell{
    private boolean isOccuped;
    private Ship hasShip;
    private boolean isShoot;
    public Cell(){
        this.isOccuped = false;
        this.hasShip = null;
        this.isShoot = false;
    }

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

    public boolean getIsOccuped(){
        return this.isOccuped;
    }

    public Ship getHasShip(){
        return this.hasShip;
    }

    public boolean getIsShoot(){
        return this.isShoot;
    }

    public void setIsOccuped(boolean b){
        this.isOccuped = b;
    }

    public void setHasShip(Ship ship){
        this.hasShip = ship;
    }

   public void setIsShoot(boolean shoot) {
          this.isShoot = shoot;       
   }

    public void ClearCell(){
        this.isOccuped = false;
        this.hasShip = null;
    }


}