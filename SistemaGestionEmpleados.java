import java.util.Scanner;

/**
 * Aplicación principal para gestionar empleados.
 *
 * <p>La clase contiene el método {@code main} que crea una instancia de {@link Empleados},
 * da de alta tres empleados de ejemplo, solicita por consola un porcentaje de aumento,
 * aplica el aumento y muestra el listado resultante.</p>
 */
public class SistemaGestionEmpleados {

    /**
     * Referencia a la instancia que gestiona la colección de empleados.
     */
    private Empleados empleados;

    /**
     * Crea un sistema de gestión asociado a una colección de empleados.
     *
     * @param empleados instancia de {@link Empleados} que contiene la nómina a gestionar.
     */
    public SistemaGestionEmpleados(Empleados empleados) {
        this.empleados = empleados;
    }

    /**
     * Delegación al método {@link Empleados#aumentarSalario(double)}.
     *
     * @param porcentaje porcentaje de aumento a aplicar.
     */
    public void aumentarSalario(double porcentaje) {
        empleados.aumentarSalario(porcentaje);
    }

    /**
     * Punto de entrada de la aplicación.
     *
     * <p>Ejemplo de uso:
     * - crea {@code Empleados} con capacidad para 3 empleados;
     * - da de alta 3 empleados con {@link Empleados#alta(Empleado)};
     * - solicita al usuario el porcentaje de aumento usando {@link Textos#MSG_PEDIR_PORCENTAJE};
     * - aplica el aumento y muestra el listado con {@link Empleados#mostrarListado()}.</p>
     *
     * @param args argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Empleados empleados = new Empleados(3);
        empleados.alta(new Empleado("Juan Pérez", "Desarrollador", 50000));
        empleados.alta(new Empleado("María López", "Diseñadora", 45000));
        empleados.alta(new Empleado("Pedro García", "Gerente", 60000));

        SistemaGestionEmpleados sistema = new SistemaGestionEmpleados(empleados);

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print(Textos.MSG_PEDIR_PORCENTAJE);
            double porcentaje = scanner.nextDouble();
            sistema.aumentarSalario(porcentaje);
        }
    }
}