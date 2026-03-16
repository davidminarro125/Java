/**
 * Representa un empleado de la empresa.
 *
 * <p>Contiene los atributos básicos de un empleado: nombre, cargo y salario.
 * Los setters y el constructor validan las entradas según las reglas de negocio
 * (nombre no vacío y con al menos dos palabras, cargo válido según {@code Cargos},
 * salario no negativo y no por debajo del convenio definido en {@code Textos}).</p>
 */
public class Empleado {
    /**
     * Nombre completo del empleado (p. ej. "Ana Ruiz").
     * Debe contener al menos dos palabras.
     */
    private String nombre;

    /**
     * Cargo del empleado. Valor normalizado a partir de {@link Cargos#getDisplayName()}.
     */
    private String cargo;

    /**
     * Salario bruto anual o mensual según la convención de la aplicación.
     * Debe ser un número real no negativo y >= {@link Textos#MIN_SALARIO_CONVENIO}.
     */
    private double salario;

    /**
     * Construye un nuevo empleado validando los campos según las reglas de negocio.
     *
     * @param nombre  Nombre completo (no nulo, no vacío y al menos dos palabras).
     * @param cargo   Cargo (cadena que debe corresponder a un valor de {@link Cargos}).
     * @param salario Salario (no NaN, no negativo y >= {@link Textos#MIN_SALARIO_CONVENIO}).
     * @throws IllegalArgumentException si algún parámetro no cumple las reglas.
     */
    public Empleado(String nombre, String cargo, double salario) {
        setNombre(nombre);
        setCargo(cargo);
        setSalario(salario);
    }

    /**
     * Obtiene el nombre del empleado.
     *
     * @return nombre almacenado.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del empleado.
     *
     * @param nombre nombre completo (no nulo, no vacío y al menos dos palabras).
     * @throws IllegalArgumentException si el nombre es nulo, vacío o contiene menos de dos palabras.
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        String[] partes = nombre.trim().split("\\s+");
        if (partes.length < 2) {
            throw new IllegalArgumentException("El nombre debe contener al menos nombre y apellido.");
        }
        this.nombre = nombre.trim();
    }

    /**
     * Obtiene el cargo del empleado.
     *
     * @return nombre legible del cargo.
     */
    public String getCargo() {
        return cargo;
    }

    /**
     * Establece el cargo del empleado.
     *
     * <p>El valor pasado se valida usando {@link Cargos#fromString(String)} y se normaliza
     * al displayName del enum.</p>
     *
     * @param cargo cadena con el cargo.
     * @throws IllegalArgumentException si el cargo es nulo, vacío o no corresponde a un valor de {@link Cargos}.
     */
    public void setCargo(String cargo) {
        if (cargo == null || cargo.trim().isEmpty()) {
            throw new IllegalArgumentException("El cargo no puede estar vacío.");
        }
        Cargos c = Cargos.fromString(cargo);
        if (c == null) {
            throw new IllegalArgumentException("Cargo no válido: " + cargo);
        }
        this.cargo = c.getDisplayName();
    }

    /**
     * Obtiene el salario del empleado.
     *
     * @return salario actual.
     */
    public double getSalario() {
        return salario;
    }

    /**
     * Establece el salario del empleado.
     *
     * @param salario valor numérico del salario.
     * @throws IllegalArgumentException si el salario es NaN, negativo o inferior a {@link Textos#MIN_SALARIO_CONVENIO}.
     */
    public void setSalario(double salario) {
        if (Double.isNaN(salario)) {
            throw new IllegalArgumentException("Salario no válido.");
        }
        if (salario < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo.");
        }
        if (salario < Textos.MIN_SALARIO_CONVENIO) {
            throw new IllegalArgumentException("Salario por debajo del convenio: " + Textos.MIN_SALARIO_CONVENIO);
        }
        this.salario = salario;
    }

    /**
     * Representación en texto del empleado.
     *
     * @return cadena con nombre, cargo y salario.
     */
    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", cargo='" + cargo + '\'' +
                ", salario=" + salario +
                '}';
    }
}