# 01.2 - Ejercicio 3: año bisiesto

El diagrama está en la [solución del ejercicio 4 del tema 01](../../t01/ej4/ejercicio04.puml). Tiene una sola decisión:

    (anyo % 4 == 0 Y anyo % 100 != 0) O anyo % 400 == 0

- `anyo % 4 == 0 Y anyo % 100 != 0`: divisible entre 4, salvo los múltiplos de 100.
- `anyo % 400 == 0`: recupera los múltiplos de 100 que también lo son de 400.

La IA puede entregarte tres decisiones anidadas en lugar de una: también es válido si los cuatro casos dan lo mismo.

| Año | % 4 == 0 | % 100 != 0 | % 400 == 0 | Resultado |
|---|---|---|---|---|
| 2024 | Sí | Sí | No | Es Bisiesto |
| 2025 | No | Sí | No | No es Bisiesto |
| 1900 | Sí | No | No | No es Bisiesto |
| 2000 | Sí | No | Sí | Es Bisiesto |
