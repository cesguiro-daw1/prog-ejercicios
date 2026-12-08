# 01.2 - Ejercicio 1: pedir la nota media

Las respuestas de la IA cambian de una vez a otra, así que aquí tienes qué mirar y una petición completa de ejemplo.

## Lo que la frase deja sin decidir

«Haz un algoritmo que calcule la media de unas notas» no dice:

- Cuántas notas hay, ni si se sabe de antemano.
- Entre qué valores está una nota y si admite decimales.
- Qué hacer con una nota no válida: parar, volver a pedirla o ignorarla.
- Qué pasa si no hay ninguna nota (división entre cero).
- Qué se muestra y con cuántos decimales.
- En qué formato quieres el algoritmo (pseudocódigo, PlantUML, un lenguaje concreto).

Comprueba cuáles de estas cosas ha decidido tu respuesta sin avisar.

## Petición completa

> **Contexto:** estoy aprendiendo algoritmos. Quiero un diagrama de actividad en PlantUML, sin código.
>
> **Entradas:** tres notas numéricas, que pueden tener decimales.
>
> **Salidas:** la nota media, o el mensaje «Nota no válida».
>
> **Reglas:** una nota es válida si está entre 0 y 10. Si alguna no lo es, se muestra el mensaje y el algoritmo termina sin calcular la media.
>
> **Casos límite:** 0 y 10 son válidas; -0.1 y 10.1 no.

Compara el resultado con la [solución del ejercicio 6 del tema 01](../../t01/ej6/ejercicio06.puml).
