package battleship.modele.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyArrayListIterator<E> implements Iterator<E>{

    private final ArrayList<E> liste;
    private int indice = 0;

    public MyArrayListIterator(ArrayList<E> liste){
        this.liste= liste;
    }

    @Override
    public boolean hasNext(){
        return this.indice < liste.size() ;
    }

    @Override
    public E next(){
        if(!this.hasNext()){
            throw new NoSuchElementException();
        }
        return liste.get(this.indice ++);
    }

}