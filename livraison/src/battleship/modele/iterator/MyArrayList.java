package battleship.modele.iterator;

import java.util.ArrayList;

public class MyArrayList<E> extends ArrayList<E>{

    @Override
    public MyArrayListIterator<E> iterator(){
        return new MyArrayListIterator<>(this);
    }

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