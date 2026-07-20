public class HolaMundo {

    static class Nodo {
        String dato;
        Nodo siguiente;

        Nodo(String dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    static class ListaEnlazada {
        private Nodo cabeza;

        public void agregar(String dato) {
            Nodo nuevoNodo = new Nodo(dato);
            if (cabeza == null) {
                cabeza = nuevoNodo;
            } else {
                Nodo actual = cabeza;
                while (actual.siguiente != null) {
                    actual = actual.siguiente;
                }
                actual.siguiente = nuevoNodo;
            }
        }

        public void mostrar() {
            Nodo actual = cabeza;
            while (actual != null) {
                System.out.print("[" + actual.dato + "] -> ");
                actual = actual.siguiente;
            }
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        System.out.println("Hola Mundo");

        ListaEnlazada lista = new ListaEnlazada();

        lista.agregar("Primer elemento");
        lista.agregar("Segundo elemento");
        lista.agregar("Tercer elemento");

        lista.mostrar();
    }
}
