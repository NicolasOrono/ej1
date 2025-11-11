package avl;
import list.LinkedList;
public interface AVLTDA<E extends Comparable<E>> {
    public boolean exists(E elemento);
    public void insert(E elemento);
    public void delete(E elemento);
    public String toString();
    public E min();
    public LinkedList<E> crearListaOrdenada();