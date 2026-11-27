import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GestorArchivos {
    private final File archivo;

    public GestorArchivos(String ruta) {
        this.archivo = new File(ruta);
    }

    public void guardar(GestionAcademica gestion) throws IOException {
        File carpeta = archivo.getParentFile();
        if (carpeta != null && !carpeta.exists() && !carpeta.mkdirs()) {
            throw new IOException("No se pudo crear la carpeta de datos.");
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, false))) {
            for (Estudiante e : gestion.getEstudiantes()) {
                int[] n = e.getNotas();
                bw.write(e.getCodigo() + ";" + e.getNombre() + ";" +
                         n[0] + ";" + n[1] + ";" + n[2]);
                bw.newLine();
            }
        }
    }

    public void cargar(GestionAcademica gestion) throws IOException {
        if (!archivo.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int numeroLinea = 0;
            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(";", -1);
                if (partes.length != 5) {
                    System.err.println("Linea " + numeroLinea + " ignorada: formato incorrecto.");
                    continue;
                }
                try {
                    int[] notas = {
                        Integer.parseInt(partes[2].trim()),
                        Integer.parseInt(partes[3].trim()),
                        Integer.parseInt(partes[4].trim())
                    };
                    Estudiante e = new Estudiante(partes[0], partes[1], notas);
                    if (!gestion.registrarEstudiante(e)) {
                        System.err.println("Linea " + numeroLinea + " ignorada: codigo duplicado.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.err.println("Linea " + numeroLinea + " ignorada: " + ex.getMessage());
                }
            }
        }
    }
}
