public class Cola {
    private Nodo frente;
    private Nodo fin;

    public Cola() {
        frente = null;
        fin = null;
    }

    // Agrega un cliente al final de la cola
    public void encolar(Cliente cliente) {
        Nodo nuevo = new Nodo(cliente);

        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    // Retira y devuelve el primer cliente de la cola
    public Cliente desencolar() {
        if (estaVacia()) {
            return null;
        }

        Cliente clienteAtendido = frente.dato;
        frente = frente.siguiente;

        if (frente == null) {
            fin = null;
        }

        return clienteAtendido;
    }

    // Verifica si la cola está vacía
    public boolean estaVacia() {
        return frente == null;
    }

    // Muestra los clientes en espera en orden de llegada
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("La cola de espera está vacía.");
            return;
        }

        Nodo actual = frente;
        int contador = 1;

        System.out.println("\n--- COLA DE ESPERA ---");
        while (actual != null) {
            System.out.println(contador + ". " + actual.dato);
            actual = actual.siguiente;
            contador++;
        }
    }
}
