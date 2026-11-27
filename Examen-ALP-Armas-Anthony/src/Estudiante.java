public class Estudiante {
    // Cambiar segun la variante asignada (A=11 ... H=18)
    public static final double LIMITE_APROBACION = 14;

    private String codigo;
    private String nombre;
    private int[] notas;

    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int[] getNotas() { return notas; }

    public double calcularPromedio() {
        int suma = 0;
        for (int n : notas) suma += n;
        return suma / 3.0; // sin division entera
    }

    public int obtenerNotaMaxima() {
        int max = notas[0];
        for (int n : notas) if (n > max) max = n;
        return max;
    }

    public int obtenerNotaMinima() {
        int min = notas[0];
        for (int n : notas) if (n < min) min = n;
        return min;
    }

    public String obtenerEstado() {
        return calcularPromedio() >= LIMITE_APROBACION ? "APROBADO" : "REPROBADO";
    }

    public String detalle() {
        return String.format("Codigo: %s | Nombre: %s | Notas: %d, %d, %d | Promedio: %.2f | Max: %d | Min: %d | Estado: %s",
                codigo, nombre, notas[0], notas[1], notas[2],
                calcularPromedio(), obtenerNotaMaxima(), obtenerNotaMinima(), obtenerEstado());
    }
}
