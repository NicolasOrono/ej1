package grafo;
// Basado en: nicolasorono/parcial-2-progra-2-/.../src/grafo/GrafoDin.java
public class GrafoDin<E> implements GrafoTDA<E> {
    private NodoVertice<E> origen;
    private int vertices;

    public GrafoDin() {
        origen = null;
        vertices = 0;
    }

    public void agregarVertice(E v) {
        if (vert2Nodo(v) != null) { return; }
        NodoVertice<E> aux = new NodoVertice<E>();
        aux.setVertice(v);
        aux.setAristas(null);
        aux.setSigVertice(origen);
        origen = aux;
        vertices++;
    }

    private NodoVertice<E> vert2Nodo(E v) {
        NodoVertice<E> aux = origen;
        while (aux != null && !aux.getVertice().equals(v))
            aux = aux.getSigVertice();
        return aux;
    }

    public void eliminarVertice(E v) {
        if (origen != null) {
            if (origen.getVertice().equals(v)) {
                origen = origen.getSigVertice();
                vertices--;
            } else {
                NodoVertice<E> aux = origen;
                while (aux.getSigVertice() != null && !aux.getSigVertice().getVertice().equals(v)) {
                    aux = aux.getSigVertice();
                }
                if (aux.getSigVertice() != null) {
                    aux.setSigVertice(aux.getSigVertice().getSigVertice());
                    vertices--;
                }
            }
        }
        NodoVertice<E> aux = origen;
        while (aux != null) {
            this.eliminarAristaNodo(aux, v);
            aux = aux.getSigVertice();
        }
    }

    private void eliminarAristaNodo(NodoVertice<E> nodo, E v) {
        NodoArista<E> aux = nodo.getAristas();
        if (aux != null) {
            if (aux.getVerticeDestino().getVertice().equals(v)) {
                nodo.setAristas(aux.getSigArista());
            } else {
                while (aux.getSigArista() != null && !aux.getSigArista().getVerticeDestino().getVertice().equals(v))
                    aux = aux.getSigArista();
                if (aux.getSigArista() != null) {
                    aux.setSigArista(aux.getSigArista().getSigArista());
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    public E[] vertices() {
        E[] salida = (E[]) new Object[vertices];
        NodoVertice<E> aux = origen;
        int i = 0;
        while (aux != null) {
            salida[i] = aux.getVertice();
            i++;
            aux = aux.getSigVertice();
        }
        return salida;
    }

    public void agregarArista(E v1, E v2, int peso) {
        NodoVertice<E> n1 = vert2Nodo(v1);
        NodoVertice<E> n2 = vert2Nodo(v2);
        if (n1 == null || n2 == null) { return; }
        if (existeArista(v1, v2)) { return; }
        NodoArista<E> aux = new NodoArista<E>();
        aux.setPeso(peso);
        aux.setVerticeDestino(n2);
        aux.setSigArista(n1.getAristas());
        n1.setAristas(aux);
    }

    public void eliminarArista(E v1, E v2) {
        NodoVertice<E> n1 = vert2Nodo(v1);
        if (n1 != null) {
            eliminarAristaNodo(n1, v2);
        }
    }

    public boolean existeArista(E v1, E v2) {
        NodoVertice<E> n1 = vert2Nodo(v1);
        if (n1 == null) return false;
        NodoArista<E> aux = n1.getAristas();
        while (aux != null && !aux.getVerticeDestino().getVertice().equals(v2)) {
            aux = aux.getSigArista();
        }
        return aux != null;
    }

    public int pesoArista(E v1, E v2) {
        NodoVertice<E> n1 = vert2Nodo(v1);
        NodoArista<E> aux = n1.getAristas();
        while (aux != null && !aux.getVerticeDestino().getVertice().equals(v2))
            aux = aux.getSigArista();
        if (aux == null) { return 0; }
        return aux.getPeso();
    }
}