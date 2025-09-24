//HeladeriaV1.java
case 1:
    // Crear un helado
    System.out.print("Tipo de helado: ");
    String tipo = sc.nextLine().trim();  // quitamos espacios extra
    Helado h = new Helado(tipo);

    System.out.print("Ingrese complementos (separados por coma, o vacío si no tiene): ");
    String entrada = sc.nextLine().trim();

    if (!entrada.isEmpty()) { // solo si escribió algo
        String[] comp = entrada.split(",");
        for (String c : comp) {
            h.agregarComplemento(c.trim());
        }
    }

    backend.crearHelado(h); // ¡Se guarda siempre!
    System.out.println("✅ Helado creado con éxito.");
    break;
//HeladeriaV2.java
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase que representa un helado con su tipo y complementos.
 */
class Helado {
    String tipo;
    ArrayList<String> complementos;

    public Helado(String tipo) {
        this.tipo = tipo;
        this.complementos = new ArrayList<>();
    }

    public void agregarComplemento(String c) {
        complementos.add(c);
    }

    @Override
    public String toString() {
        return "Helado: " + tipo + " | Complementos: " + complementos;
    }
}

/**
 * Clase que representa el BackEnd de la heladería.
 * Aquí se manejan las operaciones CRUD de los helados.
 */
class HeladeriaBackend {
    ArrayList<Helado> helados = new ArrayList<>();

    public void crearHelado(Helado h) {
        helados.add(h);
    }

    public void mostrarHelados() {
        if (helados.isEmpty()) {
            System.out.println("No hay helados registrados.");
        } else {
            for (int i = 0; i < helados.size(); i++) {
                System.out.println((i + 1) + ". " + helados.get(i));
            }
        }
    }

    public void eliminarHelado(int index) {
        if (index >= 0 && index < helados.size()) {
            helados.remove(index);
            System.out.println("✅ Helado eliminado.");
        } else {
            System.out.println("⚠ Índice inválido.");
        }
    }
}

/**
 * Clase principal para la presentación e interacción con el usuario.
 */
public class HeladeriaV2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HeladeriaBackend backend = new HeladeriaBackend();

        int opcion;
        do {
            System.out.println("\n--- Heladería ---");
            System.out.println("1. Crear helado");
            System.out.println("2. Mostrar helados");
            System.out.println("3. Eliminar helado");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
    // Crear un helado
    System.out.print("Tipo de helado: ");
    String tipo = sc.nextLine().trim();  // quitamos espacios extra
    Helado h = new Helado(tipo);

    System.out.print("Ingrese complementos (separados por coma, o vacío si no tiene): ");
    String entrada = sc.nextLine().trim();

    if (!entrada.isEmpty()) { // solo si escribió algo
        String[] comp = entrada.split(",");
        for (String c : comp) {
            h.agregarComplemento(c.trim());
        }
    }

    backend.crearHelado(h); // ¡Se guarda siempre!
    System.out.println("✅ Helado creado con éxito.");
    break;
                case 2:
                    // Mostrar helados
                    backend.mostrarHelados();
                    break;

                case 3:
                    // Eliminar un helado
                    backend.mostrarHelados();
                    System.out.print("Número de helado a eliminar: ");
                    int idx = sc.nextInt() - 1;
                    backend.eliminarHelado(idx);
                    break;

                case 0:
                    System.out.println("👋 Saliendo...");
                    break;

                default:
                    System.out.println("⚠ Opción inválida.");
            }
        } while (opcion != 0);
    }
}

