package mapa;

import excepciones.MyException;
import list.LinkedList;
import avl.PriorityQueue;

public interface MapaTDA<E> {

    void agregarCiudad(E ciudad);
    void eliminarCiudad(E ciudad);
    void conectar(E origen, E destino, int distancia) throws MyException;

    LinkedList<E> conectadas(E ciudad) throws MyException;

    LinkedList<String> masCercanas() throws MyException;

    PriorityQueue<Integer, String> conectadasPor(int distancia) throws MyException;
    void mostrarMapa() throws MyException;
}