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

    // 1. Marca el producto con '#' en el archivo original
    public static void marcarEliminado(String nombreArchivo, String productoEliminar) {
        String contenido = "";
        try {
            Scanner lector = new Scanner(new File(nombreArchivo));
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                if (linea.startsWith(productoEliminar)) {
                    linea = "#" + linea;
                }
                contenido += linea + "\n";
            }
            lector.close();

            PrintWriter escritor = new PrintWriter(nombreArchivo);
            escritor.print(contenido);
            escritor.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. Crea archivo nuevo solo con líneas que NO tienen '#'
    public static void crearArchivoSinEliminados(String nombreArchivo, String archivoActualizado) {
        try {
            Scanner lector = new Scanner(new File(nombreArchivo));
            PrintWriter escritor = new PrintWriter(archivoActualizado);
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                if (!linea.startsWith("#")) {
                    escritor.println(linea);
                }
            }
            lector.close();
            escritor.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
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
