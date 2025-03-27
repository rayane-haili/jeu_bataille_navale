package battleship.modele.util;

import java.util.List;
import battleship.modele.util.*;
import java.util.ArrayList;

/**
 * Classe abstraite AbstractModeleEcoutable représentant les écouteurs du modele.
 * @param ecouteurs liste d'écouteur du modèle.
 */
public abstract class AbstractModeleEcoutable implements ModeleEcoutable{
    private List<EcouteurModele> ecouteurs;
    /**
     * Constructeur de la classe abstraite AbstractModeleEcoutable.
     * @param ecouteurs liste d'écouteur du modèle.
     */
    public AbstractModeleEcoutable(List<EcouteurModele> ecouteurs){
        this.ecouteurs = ecouteurs;
    }

    /**
     * Méthode ajoutEcouteur qui ajoute un écouteur au modèle.
     * @param e objet de type EcouteurModele.
     */
    @Override
    public void ajoutEcouteur(EcouteurModele e){
        ecouteurs.add(e);
	}

    /**
     * Méthode retraitEcouteur qui supprime un écouteur au modèle.
     * @param e objet de type EcouteurModele.
     */
	@Override
    public void retraitEcouteur(EcouteurModele e){
        ecouteurs.remove(e);
  	}
    
    /**
     * Méthode fireChange qui informe les ecouteurs des changements.
     */
    public void fireChange(){
        for(EcouteurModele e : ecouteurs){
            e.modeleMisAjour(this);
        }
    }

    
}
