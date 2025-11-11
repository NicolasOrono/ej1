package list;

import excepciones.MyException;

public interface List<E> {
    public void addFirst(E newElement);
    public void addLast(E newElement);
    public void removeFirst() throws MyException;
    public void removeLast() throws MyException;
    public void remove(E element) throws MyException;
    public void First(); // Pone el cursor al inicio
    public void advance() throws MyException; // Avanza el cursor
    public E getCurrent() throws MyException; // Devuelve el elemento en el cursor
    public boolean atEnd(); // Verifica si el cursor llegó al final
    public int getSize();
}