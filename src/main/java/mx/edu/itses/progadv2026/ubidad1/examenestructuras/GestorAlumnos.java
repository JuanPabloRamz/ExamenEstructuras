
package mx.edu.itses.progadv2026.ubidad1.examenestructuras;

import java.nio.file.*;
import java.io.*;
import java.util.*;

public class GestorAlumnos {
    
    // Nombres de carpetas :)
    private static final String CARPETA = "db_sistema";
    private static final String RUTA_ARCHIVO = CARPETA + "/reporte_alumnos.csv";
  
    public static void main(String[] args) {
        crearCarpetaSistema();

        // Lista de alumnos
        List<String> listaAlumnos = Arrays.asList(
            "1,Juan Perez,9.5",
            "2,Maria Lopez,8.0",
            "3,Carlos Ruiz,10.0"
        );

        exportarAlumnosNIO(listaAlumnos);

        importarAlumnosIO();
    }

    //FASE DE ESTRUCTURA 
    public static void crearCarpetaSistema() {
        Path path = Paths.get(CARPETA);
        try {
            if (Files.notExists(path)) {
                Files.createDirectories(path);
                System.out.println("Carpeta '" + CARPETA + "' creada exitosamente.");
            }
        } catch (IOException e) {
            System.err.println("Error al crear la estructura: " + e.getMessage());
        }
    }

    public static void exportarAlumnosNIO(List<String> datos) {
        Path archivo = Paths.get(RUTA_ARCHIVO);
        try {
            Files.write(archivo, datos, 
                StandardOpenOption.CREATE, 
                StandardOpenOption.TRUNCATE_EXISTING
            );
            System.out.println("NIO: Datos exportados a " + RUTA_ARCHIVO);
        } catch (IOException e) {
            System.err.println("Error escribiendo con NIO: " + e.getMessage());
        }
    }

    public static void importarAlumnosIO() {
        System.out.println("\n--- LISTADO DE ALUMNOS ---");
        File file = new File(RUTA_ARCHIVO);

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] columnas = linea.split(",");
                System.out.println("ID: " + columnas[0] + " | Nombre: " + columnas[1] + " | Calif: " + columnas[2]);
            }
        } catch (IOException e) {
            System.err.println("Error leyendo con IO: " + e.getMessage());
        }
    }
}
