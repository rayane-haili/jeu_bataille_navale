package battleship.modele;

import java.util.Iterator;

public class AfficheurIterator {

    public static void afficheElements(Iterator<?> i){
        System.out.println("\n");
        while (i.hasNext()){
            System.out.println("  " + i.next());
        }
    }
}