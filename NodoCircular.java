public class NodoCircular {
    Jugador dato;
    NodoCircular siguiente;

    public NodoCircular(Jugador dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}