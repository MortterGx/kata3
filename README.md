# Kata 3 · Transformación JSON

Convertir usuarios de TSV a JSON con el número de registros aceptados y descartados.

## Entorno

JDK 17 y Maven 3.9 o compatible. Abre `pom.xml` en IntelliJ IDEA y selecciona JDK 17.

## Compilar y ejecutar

```powershell
mvn clean test
mvn exec:java
```

La clase de entrada es `software.ulpgc.katas.Main`.

## Ejecución
Sin argumentos se usa users.tsv. También se acepta una ruta TSV con
`mvn exec:java -Dexec.args="ruta/al/archivo.tsv"`. La cabecera es name y city separados por tabulador.
UserReader cuenta las filas descartadas; JsonWriter produce un objeto con users y metadata.

## Estructura

- `src/main/java` contiene `JsonWriter`, `Main`, `User`, `UserParser`, `UserReader`.
- `src/main/resources` contiene los datos de ejemplo cuando se necesitan.
- `src/test/java` contiene las pruebas JUnit.

## Repeticiones

`repeticiones/01` y `repeticiones/02` son proyectos Maven independientes.
La versión final está en la raíz. Las variantes se prepararon con asistencia.
Para verificar una variante, entra en su carpeta y ejecuta `mvn clean test`.

## Verificación

La versión raíz pasó 3 pruebas con JDK 17. También se verificaron las dos variantes.

## Vídeo

Pendiente de grabar y enlazar un vídeo propio de hasta 7 minutos.
