/**
 * Enum con los cargos válidos en la empresa.
 */
public enum Cargos {
    DESARROLLADOR("Desarrollador"),
    DISEÑADORA("Diseñadora"),
    GERENTE("Gerente"),
    ANALISTA("Analista"),
    TESTER("Tester");

    private final String displayName;

    Cargos(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static Cargos fromString(String s) {
        if (s == null) return null;
        String norm = s.trim().toLowerCase();
        for (Cargos c : values()) {
            if (c.displayName.toLowerCase().equals(norm) || c.name().toLowerCase().equals(norm)) {
                return c;
            }
        }
        return null;
    }
}