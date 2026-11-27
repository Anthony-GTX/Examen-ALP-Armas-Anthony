import java.util.ArrayList;

public class GestionAcademica {
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public ArrayList<Estudiante> getEstudiantes() { return estudiantes; }

    public void cargar(ArrayList<Estudiante> lista) { estudiantes = lista; }

    public static boolean textoValido(String t) {
        return t != null && !t.trim().isEmpty() && !t.contains(";");
    }

    public boolean existeCodigo(String codigo) {
        for (Estudiante e : estudiantes)
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) return true;
        return false;
    }

    public boolean registrar(String codigo, String nombre, int[] notas) {
        if (!textoValido(codigo) || !textoValido(nombre) || existeCodigo(codigo)) return false;
        estudiantes.add(new Estudiante(codigo.trim(), nombre.trim(), notas));
        return true;
    }

    public Estudiante buscar(String codigo) {
        for (Estudiante e : estudiantes)
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) return e;
        return null;
    }

    public void listar() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        for (Estudiante e : estudiantes) System.out.println(e.detalle());
    }

    public double promedioGeneral() {
        if (estudiantes.isEmpty()) return 0;
        double suma = 0;
        for (Estudiante e : estudiantes) suma += e.calcularPromedio();
        return suma / estudiantes.size();
    }

    // Copia ordenada de mayor a menor promedio (burbuja)
    public ArrayList<Estudiante> ordenadosPorPromedio() {
        ArrayList<Estudiante> copia = new ArrayList<>(estudiantes);
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).calcularPromedio() < copia.get(j + 1).calcularPromedio()) {
                    Estudiante aux = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, aux);
                }
            }
        }
        return copia;
    }

    public void generarReporte() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados. No se puede generar el reporte.");
            return;
        }
        int total = estudiantes.size(), aprobados = 0, reprobados = 0;
        Estudiante mejor = estudiantes.get(0), peor = estudiantes.get(0);
        for (Estudiante e : estudiantes) {
            if (e.obtenerEstado().equals("APROBADO")) aprobados++; else reprobados++;
            if (e.calcularPromedio() > mejor.calcularPromedio()) mejor = e;
            if (e.calcularPromedio() < peor.calcularPromedio()) peor = e;
        }
        double general = promedioGeneral();
        double porcentaje = aprobados * 100.0 / total;

        System.out.println("\n===== REPORTE ACADEMICO =====");
        System.out.println("Total de estudiantes: " + total);
        System.out.println("Aprobados: " + aprobados + " | Reprobados: " + reprobados);
        System.out.printf("Promedio general: %.2f%n", general);
        System.out.printf("Porcentaje de aprobados: %.2f%%%n", porcentaje);
        System.out.printf("Promedio mas alto: %s (%.2f)%n", mejor.getNombre(), mejor.calcularPromedio());
        System.out.printf("Promedio mas bajo: %s (%.2f)%n", peor.getNombre(), peor.calcularPromedio());

        System.out.println("\nEstudiantes con promedio inferior al general:");
        boolean hay = false;
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < general) {
                System.out.printf(" - %s (%.2f)%n", e.getNombre(), e.calcularPromedio());
                hay = true;
            }
        }
        if (!hay) System.out.println(" (ninguno)");

        System.out.println("\nListado de mayor a menor promedio:");
        int pos = 1;
        for (Estudiante e : ordenadosPorPromedio())
            System.out.printf(" %d. %s - %.2f - %s%n", pos++, e.getNombre(), e.calcularPromedio(), e.obtenerEstado());
    }
}
