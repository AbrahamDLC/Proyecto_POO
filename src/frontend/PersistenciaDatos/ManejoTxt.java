package frontend.PersistenciaDatos;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class ManejoTxt {

    private static final Path ARCHIVO = Path.of(System.getProperty("user.home"), "ProyectoMetodosNumericos", "sistemas.txt");

    public static void guardar(String nombre, double[][] matriz) throws IOException {

        int n = matriz.length;

        if (n == 0) {
            throw new IllegalArgumentException("La matriz está vacía");
        }

        for (double[] fila : matriz) {
            if (fila.length != n + 1) {
                throw new IllegalArgumentException("La matriz debe tener n filas y n+1 columnas");
            }
        }

        // Creamos la carpeta si todavía no existe
        Files.createDirectories(ARCHIVO.getParent());

        // Abrimos el archivo en modo agregar
        try (BufferedWriter escritor = Files.newBufferedWriter(ARCHIVO, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {

            escritor.write("[SISTEMA]");
            escritor.newLine();

            escritor.write("nombre=" + nombre);
            escritor.newLine();

            escritor.write("n=" + n);
            escritor.newLine();

            // Escribimos la matriz aumentada
            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n + 1; j++) {

                    if (j > 0) {
                        escritor.write(";");
                    }

                    escritor.write(Double.toString(matriz[i][j]));
                }

                escritor.newLine();
            }

            escritor.write("[/SISTEMA]");
            escritor.newLine();
        }
    }

    public static List<SistemaGuardado> cargarTodos()throws IOException {

        List<SistemaGuardado> sistemas = new ArrayList<>();

        // Si el archivo no existe, devolvemos una lista vacía
        if (!Files.exists(ARCHIVO)) {
            return sistemas;
        }

        try (BufferedReader lector = Files.newBufferedReader(
                ARCHIVO, StandardCharsets.UTF_8)) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                if (linea.isBlank()) {
                    continue;
                }

                if (!linea.equals("[SISTEMA]")) {
                    throw new IOException("Formato de archivo incorrecto");
                }

                // Leemos el nombre
                String lineaNombre = lector.readLine();

                // Leemos la dimensión
                String lineaN = lector.readLine();

                if (lineaNombre == null || lineaN == null
                        || !lineaNombre.startsWith("nombre=")
                        || !lineaN.startsWith("n=")) {
                    throw new IOException("Registro incompleto");
                }

                String nombre = lineaNombre.substring(7);

                int n;

                try {
                    n = Integer.parseInt(lineaN.substring(2).trim());
                } catch (NumberFormatException e) {
                    throw new IOException("Dimensión inválida", e);
                }

                if (n <= 0) {
                    throw new IOException("Dimensión inválida");
                }

                // Reconstruimos la matriz aumentada
                double[][] matriz = new double[n][n + 1];

                for (int i = 0; i < n; i++) {

                    String lineaDatos = lector.readLine();

                    if (lineaDatos == null) {
                        throw new IOException("Matriz incompleta");
                    }

                    String[] valores = lineaDatos.split(";");

                    if (valores.length != n + 1) {
                        throw new IOException("Número incorrecto de columnas");
                    }

                    try {
                        for (int j = 0; j < n + 1; j++) {
                            matriz[i][j] = Double.parseDouble(
                                    valores[j].trim()
                            );
                        }
                    } catch (NumberFormatException e) {
                        throw new IOException("Coeficiente inválido", e);
                    }
                }

                // Comprobamos el cierre del registro
                String cierre = lector.readLine();

                if (!"[/SISTEMA]".equals(cierre)) {
                    throw new IOException("Cierre de sistema incorrecto");
                }

                // Creamos el objeto y lo agregamos a la lista
                sistemas.add(new SistemaGuardado(nombre, matriz));
            }
        }

        return sistemas;
    }
}
