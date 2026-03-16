import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests JUnit5 para la clase Empleado según el análisis de caja negra.
 */
public class EmpleadoTest {

    // Casos válidos
    @Test
    public void crearEmpleadoValido_V1() {
        assertDoesNotThrow(() -> {
            Empleado e = new Empleado("Ana Ruiz", "Desarrollador", 1500.0);
            assertEquals("Ana Ruiz", e.getNombre());
            assertEquals("Desarrollador", e.getCargo());
            assertEquals(1500.0, e.getSalario());
        });
    }

    @Test
    public void crearEmpleadoValido_V2() {
        assertDoesNotThrow(() -> {
            Empleado e = new Empleado("Luis Gómez", "Diseñadora", 2000.0);
            assertEquals("Luis Gómez", e.getNombre());
            assertEquals("Diseñadora", e.getCargo());
            assertEquals(2000.0, e.getSalario());
        });
    }

    @Test
    public void crearEmpleadoValido_V3_minConvenio() {
        assertDoesNotThrow(() -> {
            Empleado e = new Empleado("María Pérez", "Gerente", Textos.MIN_SALARIO_CONVENIO);
            assertEquals("María Pérez", e.getNombre());
            assertEquals("Gerente", e.getCargo());
            assertEquals(Textos.MIN_SALARIO_CONVENIO, e.getSalario());
        });
    }

    @Test
    public void crearEmpleadoValido_V4_salarioAlto() {
        assertDoesNotThrow(() -> {
            Empleado e = new Empleado("Juan Antonio López", "Desarrollador", 100000.0);
            assertEquals("Juan Antonio López", e.getNombre());
            assertEquals("Desarrollador", e.getCargo());
            assertEquals(100000.0, e.getSalario());
        });
    }

    // Casos no válidos (deben lanzar IllegalArgumentException)
    @Test
    public void nombreVacio_DeberiaFallar() {
        assertThrows(IllegalArgumentException.class, () -> new Empleado("", "Desarrollador", 1500.0));
    }

    @Test
    public void nombreUnaPalabra_DeberiaFallar() {
        assertThrows(IllegalArgumentException.class, () -> new Empleado("Ana", "Desarrollador", 1500.0));
    }

    @Test
    public void nombreNulo_DeberiaFallar() {
        assertThrows(IllegalArgumentException.class, () -> new Empleado(null, "Desarrollador", 1500.0));
    }

    @Test
    public void cargoInvalido_DeberiaFallar() {
        assertThrows(IllegalArgumentException.class, () -> new Empleado("Ana Ruiz", "Chef", 1500.0));
    }

    @Test
    public void cargoVacio_DeberiaFallar() {
        assertThrows(IllegalArgumentException.class, () -> new Empleado("Ana Ruiz", "", 1500.0));
    }

    @Test
    public void salarioNegativo_DeberiaFallar() {
        assertThrows(IllegalArgumentException.class, () -> new Empleado("Ana Ruiz", "Desarrollador", -100.0));
    }

    @Test
    public void salarioPorDebajoConvenio_DeberiaFallar() {
        assertThrows(IllegalArgumentException.class, () -> new Empleado("Ana Ruiz", "Desarrollador", Textos.MIN_SALARIO_CONVENIO - 1));
    }

    @Test
    public void salarioNaN_DeberiaFallar() {
        assertThrows(IllegalArgumentException.class, () -> new Empleado("Ana Ruiz", "Desarrollador", Double.NaN));
    }
}