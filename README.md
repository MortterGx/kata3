# Kata 3 · Cliente de servicio web y JSON

Consumir un servicio web que devuelve JSON, transformar la respuesta y guardar el resultado en un fichero JSON.

## Objetivo

- Hacer una petición GET con `java.net.http.HttpClient`, con URL y timeout configurables.
- Comprobar el código de estado antes de deserializar la respuesta.
- Convertir el JSON a objetos Java con Gson.
- Aplicar una transformación verificable, como seleccionar campos, filtrar registros o calcular un resumen.
- Guardar el resultado transformado en JSON UTF-8 con Gson.
- Distinguir errores HTTP, fallos de conexión o timeout y JSON inválido.

## Entorno

JDK 17 y Maven 3.9 o compatible. Abre `pom.xml` en IntelliJ IDEA y selecciona JDK 17.

## Estado

Proyecto base en `develop` para preparar la kata. La base actual todavía sigue el planteamiento anterior de TSV a JSON, así que hay que rehacer el enfoque antes de mis repeticiones personales. Aún faltan esas repeticiones, el vídeo y la verificación final desde una clonación limpia antes de pasar a `main`.

## Verificación

Pendiente para la versión oficial: respuesta conocida frente al JSON esperado, error HTTP, JSON inválido y fallo de conexión o timeout. La base anterior se probó con JDK 17 ejecutando `mvn clean test` y `mvn exec:java`.

## Vídeo

Pendiente de grabar y enlazar.
