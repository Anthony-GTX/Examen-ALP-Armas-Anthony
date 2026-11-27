import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    // Variante B usada como ejemplo: promedio minimo de aprobacion = 12.
    // Cambiar este valor si el docente asigna otra variante:
    // A=11, B=12, C=13, D=14, E=15, F=16, G=17, H=18.
    private static final int LIMITE_APROBACION = 12;
    private static final String RUTA_DATOS = "datos/estudiantes.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestionAcademica gestion = new GestionAcademica(LIMITE_APROBACION);
        GestorArchivos archivos = new GestorArchivos(RUTA_DATOS);

        try {
            archivos.cargar(gestion);
            System.out.println("Registros recuperados: " + gestion.getEstudiantes().size());
        } catch (IOException e) {
            System.out.println("No se pudieron cargar los datos: " + e.getMessage());
        }

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Seleccione una opcion: ");
            switch (opcion) {
                case 1: registrar(sc, gestion); break;
                case 2: listar(gestion); break;
                case 3: buscar(sc, gestion); break;
                case 4: System.out.println(gestion.generarReporte()); break;
                case 5: guardar(archivos, gestion); break;
                case 6:
                    guardar(archivos, gestion);
                    System.out.println("Saliendo de AulaLogic. Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion incorrecta. Seleccione del 1 al 6.");
            }
        } while (opcion != 6);
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n====================================");
        System.out.println("          SISTEMA AULALOGIC");
        System.out.println("====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("====================================");
    }

    private static void registrar(Scanner sc, GestionAcademica gestion) {
        String codigo = leerTextoValido(sc, "Codigo: ");
        if (gestion.buscarPorCodigo(codigo) != null) {
            System.out.println("Error: el codigo ya existe.");
            return;
        }
        String nombre = leerTextoValido(sc, "Nombre completo: ");
        int[] notas = new int[3];
        for (int i = 0; i < notas.length; i++) {
            while (true) {
                int nota = leerEntero(sc, "Calificacion " + (i + 1) + " (0-20): ");
                if (nota >= 0 && nota <= 20) {
                    notas[i] = nota;
                    break;
                }
                System.out.println("Nota invalida. Debe estar entre 0 y 20.");
            }
        }
        Estudiante estudiante = new Estudiante(codigo, nombre, notas);
        if (gestion.registrarEstudiante(estudiante)) {
            System.out.println("Estudiante registrado correctamente.");
        } else {
            System.out.println("No se pudo registrar: codigo duplicado.");
        }
    }

    private static String leerTextoValido(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = sc.nextLine().trim();
            if (!valor.isEmpty() && !valor.contains(";")) return valor;
            System.out.println("El campo no puede estar vacio ni contener punto y coma (;).");
        }
    }

    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static void listar(GestionAcademica gestion) {
        List<Estudiante> lista = gestion.getEstudiantes();
        if (lista.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        System.out.println("\n===== LISTA DE ESTUDIANTES =====");
        for (Estudiante e : lista) {
            System.out.println(e + " | Estado: " +
                    e.obtenerEstado(gestion.getLimiteAprobacion()));
        }
    }

    private static void buscar(Scanner sc, GestionAcademica gestion) {
        System.out.print("Ingrese el codigo que desea buscar: ");
        String codigo = sc.nextLine().trim();
        Estudiante e = gestion.buscarPorCodigo(codigo);
        if (e == null) {
            System.out.println("No existe un estudiante con ese codigo.");
        } else {
            System.out.println("\n===== DATOS DEL ESTUDIANTE =====");
            System.out.println("Codigo: " + e.getCodigo());
            System.out.println("Nombre: " + e.getNombre());
            System.out.println("Notas: " + java.util.Arrays.toString(e.getNotas()));
            System.out.printf("Promedio: %.2f%n", e.calcularPromedio());
            System.out.println("Nota maxima: " + e.obtenerNotaMaxima());
            System.out.println("Nota minima: " + e.obtenerNotaMinima());
            System.out.println("Estado: " + e.obtenerEstado(gestion.getLimiteAprobacion()));
        }
    }

    private static void guardar(GestorArchivos archivos, GestionAcademica gestion) {
        try {
            archivos.guardar(gestion);
            System.out.println("Registros guardados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}
