# 01.2 - Ejercicio 2: casos de la tienda

Reglas: 10 % de descuento si la compra **supera** 100 €; envío gratis si, **tras el descuento**, quedan 80 € o más; si no, 5 €.

## Casos esperados

| Importe | Descuento | Envío | Total | Qué comprueba |
|---|---|---|---|---|
| 50 | 0 | 5 | 55 | Caso normal sin nada |
| 79.99 | 0 | 5 | 84.99 | Justo por debajo del envío gratis |
| 80 | 0 | 0 | 80 | Límite del envío gratis |
| 100 | 0 | 0 | 100 | Límite del descuento: 100 no lo supera |
| 100.10 | 10.01 | 0 | 90.09 | Justo por encima del descuento |
| 200 | 20 | 0 | 180 | Caso normal con todo |

## Traza

Sobre la [solución del ejercicio 5 del tema 01](../../t01/ej5/ejercicio05.puml):

| Importe | ¿importe > 100? | descuento | importeConDescuento | ¿>= 80? | envio | total |
|---|---|---|---|---|---|---|
| 50 | No | 0 | 50 | No | 5 | 55 |
| 79.99 | No | 0 | 79.99 | No | 5 | 84.99 |
| 80 | No | 0 | 80 | Sí | 0 | 80 |
| 100 | No | 0 | 100 | Sí | 0 | 100 |
| 100.10 | Sí | 10.01 | 90.09 | Sí | 0 | 90.09 |
| 200 | Sí | 20 | 180 | Sí | 0 | 180 |

Con estas reglas, una compra con descuento siempre queda por encima de 90 €, así que nunca paga envío.
