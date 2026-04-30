import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Simulador {
    private static Cola cola = new Cola();
    private static Pila historial = new Pila();
    private static Scanner scanner = new Scanner(System.in);
    private static final String RUTA_ARCHIVO = "data/clientes.txt";

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println(" SIMULADOR DE COLA DE ATENCIÓN AL CLIENTE");
        System.out.println(" Autor: Fabian Lima");
        System.out.println("========================================");

        cargarClientesDesdeArchivo();
        mostrarMenu();
    }

    private static void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n============== MENÚ PRINCIPAL ==============");
            System.out.println("1. Cargar clientes desde archivo");
            System.out.println("2. Agregar cliente manualmente");
            System.out.println("3. Atender siguiente cliente");
            System.out.println("4. Ver cola de espera");
            System.out.println("5. Ver historial de atenciones");
            System.out.println("6. Consultar último atendido");
            System.out.println("7. Retirar último del historial");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    cargarClientesDesdeArchivo();
                    break;
                case 2:
                    agregarClienteManual();
                    break;
                case 3:
                    atenderCliente();
                    break;
                case 4:
                    cola.mostrar();
                    break;
                case 5:
                    historial.mostrar();
                    break;
                case 6:
                    consultarUltimoAtendido();
                    break;
                case 7:
                    retirarDelHistorial();
                    break;
                case 8:
                    System.out.println("Saliendo del sistema. Gracias por utilizar el simulador.");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 8);
    }

    // Carga clientes desde el archivo clientes.txt y los encola automáticamente
    private static void cargarClientesDesdeArchivo() {
        int contador = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_ARCHIVO))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {
                if (primeraLinea && linea.equalsIgnoreCase("ID,Nombre,Servicio")) {
                    primeraLinea = false;
                    continue;
                }

                primeraLinea = false;
                String[] partes = linea.split(",");

                if (partes.length == 3) {
                    String id = partes[0].trim();
                    String nombre = partes[1].trim();
                    String servicio = partes[2].trim();

                    Cliente cliente = new Cliente(id, nombre, servicio);
                    cola.encolar(cliente);
                    contador++;
                }
            }

            System.out.println("Clientes cargados correctamente desde el archivo: " + contador);
        } catch (IOException e) {
            System.out.println("Error: no se pudo encontrar o leer el archivo " + RUTA_ARCHIVO);
        }
    }

    // Permite ingresar un cliente nuevo desde consola
    private static void agregarClienteManual() {
        System.out.println("\n--- AGREGAR CLIENTE MANUALMENTE ---");

        System.out.print("Ingrese ID: ");
        String id = scanner.nextLine();

        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese servicio: ");
        String servicio = scanner.nextLine();

        Cliente cliente = new Cliente(id, nombre, servicio);
        cola.encolar(cliente);

        System.out.println("Cliente agregado correctamente a la cola.");
    }

    // Atiende al primer cliente de la cola y lo guarda en el historial
    private static void atenderCliente() {
        Cliente clienteAtendido = cola.desencolar();

        if (clienteAtendido == null) {
            System.out.println("No hay clientes en espera para atender.");
        } else {
            historial.push(clienteAtendido);
            System.out.println("Cliente atendido correctamente:");
            System.out.println(clienteAtendido);
        }
    }

    // Consulta el cliente más recientemente atendido
    private static void consultarUltimoAtendido() {
        Cliente ultimo = historial.peek();

        if (ultimo == null) {
            System.out.println("No hay clientes atendidos en el historial.");
        } else {
            System.out.println("Último cliente atendido:");
            System.out.println(ultimo);
        }
    }

    // Retira el registro más reciente del historial
    private static void retirarDelHistorial() {
        Cliente retirado = historial.pop();

        if (retirado == null) {
            System.out.println("No hay registros para retirar del historial.");
        } else {
            System.out.println("Registro retirado del historial:");
            System.out.println(retirado);
        }
    }

    // Valida que la opción ingresada sea numérica
    private static int leerEntero() {
        while (!scanner.hasNextInt()) {
            System.out.print("Debe ingresar un número válido: ");
            scanner.next();
        }
        int numero = scanner.nextInt();
        scanner.nextLine();
        return numero;
    }
}
