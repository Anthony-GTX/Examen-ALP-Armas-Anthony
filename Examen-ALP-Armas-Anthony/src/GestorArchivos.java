import java.io.*;
import java.util.ArrayList;

public class GestorArchivos {
    private static final String CARPETA = "datos";
    private static final String RUTA = CARPETA + "/estudiantes.txt";

    // Sobrescribe el archivo completo: no se duplican registros
    public static boolean guardar(ArrayList<Estudiante> lista) {
        new File(CARPETA).mkdirs();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA))) {
            for (Estudiante e : lista) {
                int[] n = e.getNotas();
                bw.write(e.getCodigo() + ";" + e.getNombre() + ";" + n[0] + ";" + n[1] + ";" + n[2]);
                bw.newLine();
            }
            return true;
        } catch (IOException ex) {
            System.out.println("Error al guardar: " + ex.getMessage());
            return false;
        }
    }

    public static ArrayList<Estudiante> leer() {
        ArrayList<Estudiante> lista = new ArrayList<>();
        File f = new File(RUTA);
        if (!f.exists()) {
            System.out.println("No existe el archivo de datos. Se inicia con la lista vacia.");
            return lista;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] p = linea.split(";");
                if (p.length != 5) continue; // linea mal formada
                try {
                    int[] notas = {Integer.parseInt(p[2].trim()), Integer.parseInt(p[3].trim()), Integer.parseInt(p[4].trim())};
                    boolean ok = true;
                    for (int n : notas) if (n < 0 || n > 20) ok = false;
                    if (ok) lista.add(new Estudiante(p[0].trim(), p[1].trim(), notas));
                } catch (NumberFormatException ex) {
                    System.out.println("Linea ignorada (nota invalida): " + linea);
                }
            }
        } catch (IOException ex) {
            System.out.println("Error al leer: " + ex.getMessage());
        }
        return lista;
    }
}
