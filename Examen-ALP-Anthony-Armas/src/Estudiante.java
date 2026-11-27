import java.util.Arrays;

public class Estudiante {
    private final String codigo;
    private final String nombre;
    private final int[] notas;

    public Estudiante(String codigo, String nombre, int[] notas) {
        if (codigo == null || codigo.trim().isEmpty() || codigo.contains(";")) {
            throw new IllegalArgumentException("Codigo invalido.");
        }
        if (nombre == null || nombre.trim().isEmpty() || nombre.contains(";")) {
            throw new IllegalArgumentException("Nombre invalido.");
        }
        if (notas == null || notas.length != 3) {
            throw new IllegalArgumentException("Se requieren exactamente tres notas.");
        }
        for (int nota : notas) {
            if (nota < 0 || nota > 20) {
                throw new IllegalArgumentException("Las notas deben estar entre 0 y 20.");
            }
        }
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.notas = Arrays.copyOf(notas, notas.length);
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int[] getNotas() { return Arrays.copyOf(notas, notas.length); }

    public double calcularPromedio() {
        return (notas[0] + notas[1] + notas[2]) / 3.0;
    }

    public int obtenerNotaMaxima() {
        return Math.max(notas[0], Math.max(notas[1], notas[2]));
    }

    public int obtenerNotaMinima() {
        return Math.min(notas[0], Math.min(notas[1], notas[2]));
    }

    public String obtenerEstado(int limiteAprobacion) {
        return calcularPromedio() >= limiteAprobacion ? "APROBADO" : "REPROBADO";
    }

    @Override
    public String toString() {
        return String.format(
            "%s | %s | Notas: %s | Promedio: %.2f | Max: %d | Min: %d",
            codigo, nombre, Arrays.toString(notas), calcularPromedio(),
            obtenerNotaMaxima(), obtenerNotaMinima()
        );
    }
}
