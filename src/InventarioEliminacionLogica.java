import java.io.*;
import java.util.Scanner;

public class InventarioEliminacionLogica {
    // Método para mostrar contenido de un archivo
    public static void mostrarArchivo(String nombreArchivo) {
        System.out.println("Contenido del archivo: " + nombreArchivo);
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
        System.out.println("-------------------------");
    }

    // Métodos a implementar
    // 1. Marcar un registro como eliminado agregando '#' al inicio si coincide con el producto indicado
    public static void marcarEliminado(String nombreArchivo, String productoEliminar) {
        // Completar implementación
        try {
            BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));
            StringBuilder contenido = new StringBuilder();
            String linea;

            while ((linea = lector.readLine()) != null) {

                if (productoEliminar.equals("Camiseta") && linea.contains("Camiseta")) {
                    linea = "#" + linea;

                } else if (productoEliminar.equals("Pantalón") && linea.contains("Pantalón")) {
                    linea = "#" + linea;

                } else if (productoEliminar.equals("Zapatos") && linea.contains("Zapatos")) {
                    linea = "#" + linea;

                } else if (productoEliminar.equals("Gorra") && linea.contains("Gorra")) {
                    linea = "#" + linea;
                }

                contenido.append(linea).append("\n");
            }

            lector.close();

            BufferedWriter escritor = new BufferedWriter(new FileWriter(nombreArchivo));
            escritor.write(contenido.toString());
            escritor.close();

            System.out.println("Producto marcado como eliminado.");

        } catch (IOException e) {
            System.out.println("Error al procesar el archivo.");
            e.printStackTrace();
        }

    }

    // 2. Crear un nuevo archivo sin los registros marcados como eliminados
    public static void crearArchivoSinEliminados(String archivoOriginal, String archivoNuevo) {
        try {
            BufferedReader lector = new BufferedReader(new FileReader(archivoOriginal));
            BufferedWriter escritor = new BufferedWriter(new FileWriter(archivoNuevo));

            String linea;

            while ((linea = lector.readLine()) != null) {

                if (!linea.startsWith("#")) {
                    escritor.write(linea);
                    escritor.newLine();
                }

            }

            lector.close();
            escritor.close();

            System.out.println("Archivo creado sin registros eliminados.");

        } catch (IOException e) {
            System.out.println("Error al procesar el archivo.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String archivo = "inventario.txt";

        mostrarArchivo(archivo);

        System.out.print("Ingrese el nombre del producto para eliminar lógicamente: ");
        String productoEliminar = sc.nextLine();

        marcarEliminado(archivo, productoEliminar);
        mostrarArchivo(archivo);

        String archivoActualizado = "inventario_actualizado.txt";
        crearArchivoSinEliminados(archivo, archivoActualizado);
        mostrarArchivo(archivoActualizado);

        sc.close();
    }
}
