import java.util.Random;

public class ListaCircular {
    NodoCircular actual;

    public void insertarJugador(String nombre) {
        Jugador j = new Jugador(nombre);
        NodoCircular nuevo = new NodoCircular(j);

        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual;
        } else {
            NodoCircular aux = actual;
            while (aux.siguiente != actual) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
            nuevo.siguiente = actual;
        }
    }

    public void eliminarActual() {
        if (actual == null) return;

        if (actual.siguiente == actual) {
            actual = null;
            return;
        }

        NodoCircular aux = actual;
        while (aux.siguiente != actual) {
            aux = aux.siguiente;
        }

        aux.siguiente = actual.siguiente;
        actual = actual.siguiente;
    }

    public void avanzar() {
        if (actual != null) {
            actual = actual.siguiente;
        }
    }

    public void jugar() {
        Random r = new Random();

        while (actual != null && actual.siguiente != actual) {
            int puntos = r.nextInt(10);
            actual.dato.puntos += puntos;

            System.out.println(actual.dato.nombre + " tiene " + actual.dato.puntos);

            if (actual.dato.puntos > 20) {
                System.out.println("Eliminado: " + actual.dato.nombre);
                eliminarActual();
            } else {
                avanzar();
            }
        }

        if (actual != null) {
            System.out.println("Ganador: " + actual.dato.nombre);
        }
    }
}