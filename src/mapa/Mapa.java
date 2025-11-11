package mapa;

import grafo.GrafoDin;
import grafo.GrafoTDA;
import list.List;
import list.LinkedList;
import mapa.MapaTDA;
import avl.PriorityQueue;
import avl.Heap;
import avl.Entry;
import excepciones.MyException;

public class Mapa<E> implements MapaTDA<E> {

    private GrafoTDA<E> grafo;

    public Mapa() {
        this.grafo = new GrafoDin<>();
    }

    @Override
    public void agregarCiudad(E ciudad) {
        this.grafo.agregarVertice(ciudad);
    }

    @Override
    public void eliminarCiudad(E ciudad) {
        this.grafo.eliminarVertice(ciudad);
    }

    @Override
    public void conectar(E origen, E destino, int distancia) throws MyException {
        if (distancia <= 0) {
            throw new MyException("La distancia debe ser positiva");
        }
        this.grafo.agregarArista(origen, destino, distancia);
        this.grafo.agregarArista(destino, origen, distancia);
    }

    @Override
    public LinkedList<E> conectadas(E ciudad) throws MyException {
        LinkedList<E> listaConectadas = new LinkedList<>();
        E[] todas = this.grafo.vertices();
        for (int i = 0; i < todas.length; i++) {
            if (todas[i] != null) {
                E destino = todas[i];
                if (this.grafo.existeArista(ciudad, destino)) {
                    listaConectadas.addLast(destino);
                }
            }
        }
        return listaConectadas;
    }

    @Override
    public LinkedList<String> masCercanas() throws MyException {
        LinkedList<String> listaMasCercanas = new LinkedList<>();
        int minDistancia = -1;
        E[] todas = this.grafo.vertices();
        if (todas.length == 0) {
            return listaMasCercanas;
        }

        for (int i = 0; i < todas.length; i++) {
            if (todas[i] == null) continue;
            E origen = todas[i];
            for (int j = 0; j < todas.length; j++) {
                if (todas[j] == null) continue;
                E destino = todas[j];

                if (this.grafo.existeArista(origen, destino)) {
                    int peso = this.grafo.pesoArista(origen, destino);
                    String ruta = "(" + origen + " -> " + destino + ")";

                    if (minDistancia == -1 || peso < minDistancia) {
                        minDistancia = peso;
                        listaMasCercanas = new LinkedList<>();
                        listaMasCercanas.addFirst(ruta);
                    } else if (peso == minDistancia && minDistancia != -1) {
                        listaMasCercanas.addFirst(ruta);
                    }
                }
            }
        }
        return listaMasCercanas;
    }

    @Override
    public Priority