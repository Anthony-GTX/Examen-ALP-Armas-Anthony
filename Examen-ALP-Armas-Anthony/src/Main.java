import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static GestionAcademica gestion = new GestionAcademica();

    public static void main(String[] args) {
        gestion.cargar(GestorArchivos.leer());
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1: registrar(); break;
                case 2: gestion.listar(); break;
                case 3: buscar(); break;
                case 4: gestion.generarReporte(); break;
                case 5:
                    if (GestorArchivos.guardar(gestion.getEstudiantes()))
                        System.out.println("Registros guardados correctamente.");
                    break;
                case 6:
                    GestorArchivos.guardar(gestion.getEstudiantes());
                    System.out.println("Registros guardados. Hasta pronto.");
                    break;
                default: System.out.println("Opcion incorrecta. Intente de nuevo.");
            }
        } while (opcion != 6);
    }

    private static void mostrarMenu() {
        System.out.println("\n=====================================");
        System.out.println(" SISTEMA AULALOGIC");
        System.out.println("=====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("=====================================");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    private static void registrar() {
        String codigo;
        while (true) {
            System.out.print("Codigo: ");
            codigo = sc.nextLine();
            if (!GestionAcademica.textoValido(codigo)) System.out.println("Codigo invalido (vacio o con punto y coma).");
            else if (gestion.existeCodigo(codigo)) System.out.println("Ese codigo ya existe.");
            else break;
        }
        String nombre;
        while (true) {
            System.out.print("Nombre completo: ");
            nombre = sc.nextLine();
            if (GestionAcademica.textoValido(nombre)) break;
            System.out.println("Nombre invalido (vacio o con punto y coma).");
        }
        int[] notas = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                notas[i] = leerEntero("Calificacion " + (i + 1) + " (0-20): ");
                if (notas[i] < 0 || notas[i] > 20) System.out.println("La nota debe estar entre 0 y 20.");
            } while (notas[i] < 0 || notas[i] > 20);
        }
        if (gestion.registrar(codigo, nombre, notas)) System.out.println("Estudiante registrado correctamente.");
        else System.out.println("No se pudo registrar al estudiante.");
    }

    private static void buscar() {
        System.out.print("Codigo a buscar: ");
        Estudiante e = gestion.buscar(sc.nextLine());
        if (e == null) System.out.println("No existe un estudiante con ese codigo.");
        else System.out.println(e.detalle());
    }
}
