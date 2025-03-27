package battleship.modele.iterator;

import java.util.ArrayList;

/**
 * Classe MyArrayList représentant une liste chainée.
 */
public class MyArrayList<E> extends ArrayList<E>{

    /**
     * Méthode iterator qui redefinit iterator de la classe.
     */
    @Override
    public MyArrayListIterator<E> iterator(){
        return new MyArrayListIterator<>(this);
    }

    /**
     * Méthode toString modifiant l'affichage de la liste.
     */
    @Override
    public String toString(){
        MyArrayListIterator<E> myIter = new MyArrayListIterator<>(this);
        String chaine= "";
        while (myIter.hasNext()){
            chaine += myIter.next();
        }
        return chaine;
    }

}