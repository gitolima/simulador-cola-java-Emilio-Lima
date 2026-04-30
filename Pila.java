public class Pila {
    private Nodo tope;

    public Pila() {
        tope = null;
    }

    // Agrega un cliente al historial de atenciones
    public void push(Cliente cliente) {
        Nodo nuevo = new Nodo(cliente);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    // Retira el último cliente registrado en el historial
    public Cliente pop() {
        if (estaVacia()) {
            return null;
        }

        Cliente cliente = tope.dato;
        tope = tope.siguiente;
        return cliente;
    }

    // Consulta el último cliente atendido sin eliminarlo
    public Cliente peek() {
        if (estaVacia()) {
            return null;
        }
        return tope.dato;
    }

    // Verifica si el historial está vacío
    public boolean estaVacia() {
        return tope == null;
    }

    // Muestra el historial desde el más reciente al más antiguo
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("El historial de atenciones está vacío.");
            return;
        }

        Nodo actual = tope;
        int contador = 1;

        System.out.println("\n--- HISTORIAL DE ATENCIONES ---");
        while (actual != null) {
            System.out.println(contador + ". " + actual.dato);
            actual = actual.siguiente;
            contador++;
        }
    }
}
