package battleship.util;

import java.util.List;



import java.util.ArrayList;

public abstract class AbstractModeleEcoutable implements ModeleEcoutable{
    private  List<EcouteurModele> ecouteurs =  new ArrayList<>();;

    //constructeurs
   

    //getter 

    // les methodes abonner et desabonner 
    	@Override
    	public void ajoutEcouteur(EcouteurModele e){
        ecouteurs.add(e);
	}
	@Override 
    	public void retraitEcouteur(EcouteurModele e){
        ecouteurs.remove(e);
  	}
	@Override 
    	public void fireChange(){
        for(EcouteurModele e : ecouteurs){
            e.modeleMisAjour(this);
        }
    }

    
}
