# 01.2 - Ejercicio 4: una regla nueva para el salario

La regla la inventas tú; este es un ejemplo de petición que se entiende sin preguntar nada.

> **Contexto:** diagrama de actividad en PlantUML para calcular el salario mensual de una persona.
>
> **Entradas:** horas trabajadas en el mes y precio por hora, ambos no negativos.
>
> **Reglas:**
> 1. Las primeras 160 horas se pagan al precio por hora.
> 2. Cada hora por encima de 160 se paga al precio por hora multiplicado por 1,5.
> 3. El salario bruto es la suma de las dos partes.
> 4. Si el bruto supera 1000 €, se retiene un 15 % de IRPF sobre todo el bruto; si no, un 10 %.
>
> **Salidas:** salario bruto, retención y salario neto.
>
> **Casos límite:** con 160 horas exactas no hay horas extra. Con un bruto de 1000 € exactos la retención es del 10 %.

| Horas | Precio | Bruto | Retención | Neto |
|---|---|---|---|---|
| 100 | 10 | 1000 | 100 | 900 |
| 160 | 10 | 1600 | 240 | 1360 |
| 170 | 10 | 1750 | 262.50 | 1487.50 |
