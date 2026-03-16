# TESTING — Análisis de caja negra para la clase Empleado

## Criterios de aceptación (resumen)
- Nombre: no nulo, no vacío y al menos dos palabras (nombre + apellido).
- Cargo: debe pertenecer a la lista de cargos definida en `Cargos` (p. ej. "Desarrollador", "Diseñadora", "Gerente").
- Salario: no NaN, no negativo y >= convenio (`Textos.MIN_SALARIO_CONVENIO`, por defecto 1000.0).

---

## 1) Análisis de los parámetros
| Parámetro | Tipo | Restricciones aceptables | Valores límite relevantes |
|---|---:|---|---:|
| nombre | String | no nulo, trim() no vacío, >= 2 palabras | "" (vacío), "Ana" (1 palabra), null |
| cargo | String | no nulo, debe resolverse en `Cargos.fromString(...)` | "Desarrollador" (válido), "chef" (inválido) |
| salario | double | no NaN, >= 0, >= `Textos.MIN_SALARIO_CONVENIO` | -1.0 (negativo), 0.0, `MIN_SALARIO_CONVENIO - 1`, `MIN_SALARIO_CONVENIO` |

---

## 2) Casos válidos (esperado: creación OK / setters aceptan el valor)
| ID | nombre | cargo | salario | Resultado esperado |
|---:|---|---|---:|---|
| V1 | "Ana Ruiz" | "Desarrollador" | 1500.0 | Constructor OK |
| V2 | "Luis Gómez" | "Diseñadora" | 2000.0 | Constructor OK |
| V3 | "María Pérez" | "Gerente" | `Textos.MIN_SALARIO_CONVENIO` | Constructor OK (igual al convenio) |
| V4 | "Juan Antonio López" | "Desarrollador" | 100000.0 | Constructor OK (salario alto) |

Notas: Los cargos se comparan case-insensitive mediante `Cargos.fromString(...)`. Los nombres deben tener al menos dos tokens separados por espacios.

---

## 3) Casos no válidos (esperado: lanzar IllegalArgumentException / rechazo)
| ID | nombre | cargo | salario | Resultado esperado |
|---:|---|---|---:|---|
| N1 | "" | "Desarrollador" | 1500.0 | Error: nombre vacío |
| N2 | "Ana" | "Desarrollador" | 1500.0 | Error: menos de 2 palabras |
| N3 | null | "Desarrollador" | 1500.0 | Error: nombre nulo |
| N4 | "Ana Ruiz" | "Chef" | 1500.0 | Error: cargo no válido |
| N5 | "Ana Ruiz" | "" | 1500.0 | Error: cargo vacío |
| N6 | "Ana Ruiz" | "Desarrollador" | -100.0 | Error: salario negativo |
| N7 | "Ana Ruiz" | "Desarrollador" | `Textos.MIN_SALARIO_CONVENIO - 1` | Error: salario por debajo del convenio |
| N8 | "Ana Ruiz" | "Desarrollador" | NaN | Error: salario no válido (NaN) |

---

## Observaciones para la implementación de tests
- Cada caso válido/no válido se implementará como un test JUnit5:
  - Casos válidos: assertDoesNotThrow y comprobación de getters.
  - Casos no válidos: assertThrows(IllegalArgumentException.class, ...).
- Usar `Cargos.fromString(...)` internamente para validar cargos.
- Usar la constante `Textos.MIN_SALARIO_CONVENIO` en los tests para mantener la coherencia con la aplicación.

