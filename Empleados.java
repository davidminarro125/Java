
/**
 * Gestión de la colección de empleados.
 *
 * <p>Esta clase encapsula un arreglo de {@link Empleado} (atributo {@code lista})
 * y proporciona operaciones comunes: alta de empleado, aumento de salario en lote
 * y visualización del listado.</p>
 */
public class Empleados {
    /**
     * Array que contiene las referencias a los empleados almacenados.
     * El tamaño se fija en el constructor.
     */
    public Empleado[] lista;

    /**
     * Crea la estructura para almacenar hasta {@code capacidad} empleados.
     *
     * @param capacidad número máximo de empleados que puede contener la lista.
     */
    public Empleados(int capacidad) {
        this.lista = new Empleado[capacidad];
    }

    /**
     * Da de alta un empleado en la primera posición libre disponible.
     *
     * <p>Comprueba que el parámetro {@code empleado} no sea {@code null} y evita
     * añadir duplicados por nombre (comparación case-insensitive).</p>
     *
     * @param empleado empleado a añadir.
     * @return {@code true} si el alta se realizó correctamente; {@code false} si el parámetro
     * era nulo, ya existía un empleado con el mismo nombre o no había espacio.
     */
    public boolean alta(Empleado empleado) {
        if (empleado == null) {
            System.out.println("Empleado inválido.");
            return false;
        }

        // evitar duplicados por nombre (case-insensitive)
        for (Empleado e : lista) {
            if (e != null && e.getNombre().equalsIgnoreCase(empleado.getNombre())) {
                System.out.println("El empleado ya existe: " + empleado.getNombre());
                return false;
            }
        }

        for (int i = 0; i < lista.length; i++) {
            if (lista[i] == null) {
                lista[i] = empleado;
                return true;
            }
        }

        System.out.println(Textos.MSG_NO_ESPACIO);
        return false;
    }

    /**
     * Aumenta el salario de todos los empleados almacenados por un porcentaje.
     *
     * <p>Por ejemplo, {@code porcentaje = 10} incrementa los salarios en un 10%.</p>
     *
     * @param porcentaje porcentaje de aumento (valor en porcentaje, no fracción).
     */
    public void aumentarSalario(double porcentaje) {
        for (Empleado empleado : lista) {
            if (empleado != null) {
                double nuevoSalario = empleado.getSalario() * (1 + porcentaje / 100.0);
                empleado.setSalario(nuevoSalario);
            }
        }
    }

    /**
     * Muestra por consola el listado de empleados existentes.
     *
     * <p>Imprime un encabezado definido en {@link Textos#MSG_LISTA_EMPLEADOS} y a continuación
     * cada empleado no nulo utilizando {@link Empleado#toString()}.</p>
     */
    public void mostrarListado() {
        System.out.println(Textos.MSG_LISTA_EMPLEADOS);
        for (Empleado empleado : lista) {
            if (empleado != null) {
                System.out.println(empleado);
            }
        }
    }
}