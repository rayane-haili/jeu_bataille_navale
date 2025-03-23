package battleship.modele.util;

import java.util.List;
import battleship.modele.util.*;
import java.util.ArrayList;

public abstract class AbstractModeleEcoutable implements ModeleEcoutable{
    private List<EcouteurModele> ecouteurs;
    public AbstractModeleEcoutable(List<EcouteurModele> ecouteurs){
        this.ecouteurs = ecouteurs;
    }

    @Override
    public void ajoutEcouteur(EcouteurModele e){
        ecouteurs.add(e);
	}
	@Override
    public void retraitEcouteur(EcouteurModele e){
        ecouteurs.remove(e);
  	}
	
    public void fireChange(){
        for(EcouteurModele e : ecouteurs){
            e.modeleMisAjour(this);
        }
    }

    
}
