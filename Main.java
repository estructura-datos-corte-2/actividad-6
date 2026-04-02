public class Main {
    public static void main(String[] args) {
        ListaCircular lista = new ListaCircular();

        lista.insertarJugador("Juan");
        lista.insertarJugador("Pedro");
        lista.insertarJugador("Ana");
        lista.insertarJugador("Luis");

        lista.jugar();
    }
}