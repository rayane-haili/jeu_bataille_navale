package battleship.modele.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Classe MyArrayListIterator représentant un iterateur sur une liste chainée.
 * @param liste liste chainée.
 */
public class MyArrayListIterator<E> implements Iterator<E>{
    private final ArrayList<E> liste;
    private int indice = 0;
    /**
     * Constructeur de la classe MyArrayListIterator.
     * @param liste liste chainée.
     */
    public MyArrayListIterator(ArrayList<E> liste){
        this.liste= liste;
    }

    /**
     * Méthode hasNext qui renvoie un booléen, vrai si il y a un element suivant, sinon false.
     */
    @Override
    public boolean hasNext(){
        return this.indice < liste.size() ;
    }

    /**
     * Méthode next qui renvoie l'element suivant de la liste chainée.
     */
    @Override
    public E next(){
        if(!this.hasNext()){
            throw new NoSuchElementException();
        }
        return liste.get(this.indice ++);
    }

}