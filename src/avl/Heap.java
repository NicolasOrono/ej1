package avl;
import list.MyException;
import java.util.Comparator;
public class Heap<K extends Comparable<K>, V> implements PriorityQueue<K, V> {

    private AVLTDA<Entry<K, V>> arbol;
    private int size;

    public Heap() {
        Comparator<Entry<K, V>> comp = new DefaultComparator<>();
        this.arbol = new AVL<>(comp);
        this.size = 0;
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public Entry<K, V> min() throws MyException {
        if (isEmpty()) {
            throw new MyException("Cola con prioridad vacia");
        }
        return arbol.min();
    }
    public void insert(K key, V value) {
        Entry<K, V> nueva = new Entry<>(key, value);
        arbol.insert(nueva);
        size++;
    }
    public Entry<K, V> removeMin() throws MyException {
        if (isEmpty()) {
            throw new MyException("Cola con prioridad vacia");
        }
        Entry<K, V> salida = arbol.min();
        if (salida != null) {
            arbol.delete(salida);
            size--;
        }
        return salida;
    }
}