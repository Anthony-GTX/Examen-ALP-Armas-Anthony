import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionAcademica {
    private final ArrayList<Estudiante> estudiantes = new ArrayList<>();
    private final int limiteAprobacion;

    public GestionAcademica(int limiteAprobacion) {
        if (limiteAprobacion < 0 || limiteAprobacion > 20) {
            throw new IllegalArgumentException("El limite debe estar entre 0 y 20.");
        }
        this.limiteAprobacion = limiteAprobacion;
    }

    public int getLimiteAprobacion() { return limiteAprobacion; }
    public List<Estudiante> getEstudiantes() { return new ArrayList<>(estudiantes); }

    public boolean registrarEstudiante(Estudiante estudiante) {
        if (estudiante == null || buscarPorCodigo(estudiante.getCodigo()) != null) {
            return false;
        }
        estudiantes.add(estudiante);
        return true;
    }

    public Estudiante buscarPorCodigo(String codigo) {
        if (codigo == null) return null;
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) return e;
        }
        return null;
    }

    public List<Estudiante> listarOrdenadosPorPromedio() {
        ArrayList<Estudiante> ordenados = new ArrayList<>(estudiantes);
        ordenados.sort(Comparator.comparingDouble(Estudiante::calcularPromedio).reversed());
        return ordenados;
    }

    public String generarReporte() {
        if (estudiantes.isEmpty()) {
            return "No existen estudiantes registrados. No se puede calcular el reporte.";
        }

        int aprobados = 0;
        double suma = 0;
        Estudiante mayor = estudiantes.get(0);
        Estudiante menor = estudiantes.get(0);

        for (Estudiante e : estudiantes) {
            double promedio = e.calcularPromedio();
            suma += promedio;
            if (promedio >= limiteAprobacion) aprobados++;
            if (promedio > mayor.calcularPromedio()) mayor = e;
            if (promedio < menor.calcularPromedio()) menor = e;
        }

        double general = suma / estudiantes.size();
        double porcentaje = aprobados * 100.0 / estudiantes.size();
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== REPORTE ACADEMICO =====\n");
        sb.append("Total de estudiantes: ").append(estudiantes.size()).append('\n');
        sb.append("Aprobados: ").append(aprobados).append('\n');
        sb.append("Reprobados: ").append(estudiantes.size() - aprobados).append('\n');
        sb.append(String.format("Promedio general: %.2f%n", general));
        sb.append(String.format("Porcentaje de aprobados: %.2f%%%n", porcentaje));
        sb.append(String.format("Promedio mas alto: %s (%.2f)%n",
                mayor.getNombre(), mayor.calcularPromedio()));
        sb.append(String.format("Promedio mas bajo: %s (%.2f)%n",
                menor.getNombre(), menor.calcularPromedio()));
        sb.append("Estudiantes bajo el promedio general:\n");
        boolean hayInferiores = false;
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < general) {
                sb.append(" - ").append(e.getNombre()).append(" (")
                  .append(String.format("%.2f", e.calcularPromedio())).append(")\n");
                hayInferiores = true;
            }
        }
        if (!hayInferiores) sb.append(" - Ninguno\n");

        sb.append("Ranking (mayor a menor):\n");
        int posicion = 1;
        for (Estudiante e : listarOrdenadosPorPromedio()) {
            sb.append(posicion++).append(". ").append(e.getNombre())
              .append(" - ").append(String.format("%.2f", e.calcularPromedio()))
              .append(" - ").append(e.obtenerEstado(limiteAprobacion)).append('\n');
        }
        return sb.toString();
    }
}
