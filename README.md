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

## Estado y repeticiones

La raíz de `develop` contiene un proyecto base preparado con asistencia para estudiar la kata. No es todavía la versión final de entrega: faltan las repeticiones personales de Miguel en sesiones separadas, con registro de tiempo, errores, atajos y ayuda recibida.

Cuando se realicen, se enlazarán aquí como `repeticiones-personales/01`, `02` y `03`. La integración en `main` se hará al cerrar la kata, tras el vídeo y la clonación limpia final.

## Verificación

El proyecto base de la raíz pasó sus pruebas con JDK 17 según la verificación registrada al prepararlo. La verificación final se repetirá desde una clonación limpia antes de integrar en `main`.

## Vídeo

Pendiente de grabar y enlazar un vídeo propio de hasta 7 minutos.
