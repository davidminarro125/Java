# # Parcial 2 - Gestión de Empleados

Autor: David Miñarro  
GitHub: https://github.com/davidminarro125  
Versión: 1.0

## Descripción
Proyecto Java sencillo para la gestión de empleados. Incluye:
- Clase `Empleado` con validaciones (nombre, cargo, salario).
- Clase `Empleados` que gestiona la colección (`lista`) y operaciones (`alta`, `aumentarSalario`, `mostrarListado`).
- Clase `SistemaGestionEmpleados` con `main` que demuestra el uso.
- Enum `Cargos` con los cargos válidos.
- Clase `Textos` con constantes (mensajes y valores).
- Tests JUnit 5 en `EmpleadoTest.java`.
- Documento `TESTING.md` con análisis de caja negra.

## Estructura de ficheros
- Empleado.java  
- Empleados.java  
- SistemaGestionEmpleados.java  
- Cargos.java  
- Textos.java  
- EmpleadoTest.java  
- TESTING.md  
- README.md

## Requisitos
- JDK 11+ instalado.
- Para ejecutar tests sin Maven/Gradle: descargar `junit-platform-console-standalone-<version>.jar` y colocar en `lib\`.

## Compilar y ejecutar (Windows)
1. Compilar:
   javac -d out *.java

2. Ejecutar la aplicación:
   java -cp out SistemaGestionEmpleados

## Ejecutar tests JUnit 5 (sin Maven/Gradle)
1. Descargar jar standalone (ej: `junit-platform-console-standalone-1.9.4.jar`) y copiarlo a `lib\`.

2. Compilar incluyendo el jar:
   javac -d out -cp lib\junit-platform-console-standalone-1.9.4.jar *.java

3. Ejecutar tests:
   java -jar lib\junit-platform-console-standalone-1.9.4.jar --class-path out --scan-class-path

## JavaDoc
Generar documentación:
javadoc -d doc *.java

## TESTING
Revisar `TESTING.md` para el análisis de caja negra (parámetros, casos válidos y no válidos). Los tests en `EmpleadoTest.java` implementan esos casos.

## Subir a GitHub (crear repositorio "Parcial-2")
1. Inicializar repo local y primer commit:
   git init
   git add .
   git commit -m "Parcial 2 - gestión empleados"

2. Crear el repo en GitHub (web) con nombre `Parcial-2` o usar la CLI `gh`:
   gh repo create davidminarro125/Parcial-2 --public --confirm

3. Añadir remoto y subir:
   git remote add origin https://github.com/davidminarro125/Parcial-2.git
   git branch -M main
   git push -u origin main

> Nota: No puedo crear el repo por ti. Después de subir, comparte la URL del repositorio para que la valide.

## Contacto / Autor
David Miñarro — https://github.com/davidminarro125
