package battleship.modele.iterator;

import java.util.Iterator;

/**
 * Classe AfficheurIterator qui affiche le contenu de la collection donnée.
 */
public class AfficheurIterator {
  
    /**
     * Méthode afficheElements (main).
     * @param i un iterateur.
     */
    public static void afficheElements(Iterator<?> i){
        System.out.println("\n");
        while (i.hasNext()){
            System.out.println("  " + i.next());
        }
    }
}