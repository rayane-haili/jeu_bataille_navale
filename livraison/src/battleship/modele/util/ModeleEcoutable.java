package battleship.modele.util;

/**
 * Interface ModeleEcoutable.
 */
public interface ModeleEcoutable{

    public abstract void ajoutEcouteur(EcouteurModele e);
    public abstract void retraitEcouteur(EcouteurModele e);

}

