# prog-ejercicios

Soluciones de los ejercicios de los temas 01 a 06 de Programación (1.º DAW). Cada ejercicio tiene
su carpeta, su commit y su tag.

| Tema | Carpeta | Tags |
|---|---|---|
| [01 - Algoritmos y pensamiento computacional](https://cesguiro.es/doku.php?id=clase:daw:prog:algortimos) | [t01](t01) | `t01-ej1` … `t01-ej10` |
| [01.2 - Trabajar con IA](https://cesguiro.es/doku.php?id=clase:daw:prog:ia) | [t01.2](t01.2) | `t01.2-ej1` … `t01.2-ej4` |
| [02.1 - Fundamentos de Java](https://cesguiro.es/doku.php?id=clase:daw:prog:java-fundamentos) | [t02.1](t02.1) | `t02.1-ej1a` … `t02.1-ej15b` |
| [02.2 - Funciones](https://cesguiro.es/doku.php?id=clase:daw:prog:funciones) | [t02.2](t02.2) | `t02.2-ej16a` … `t02.2-ej21b` |
| [03.1 - POO I](https://cesguiro.es/doku.php?id=clase:daw:prog:poo1) | [t03.1](t03.1) | `t03.1-ej1a` … `t03.1-ej2b` |
| [03.2 - POO II](https://cesguiro.es/doku.php?id=clase:daw:prog:poo2) | [t03.2](t03.2) | `t03.2-ej1` … `t03.2-ej4` |
| [04 - Colecciones y Maps](https://cesguiro.es/doku.php?id=clase:daw:prog:colecciones) | [t04](t04) | `t04-ej1` … `t04-ej8` |
| [05 - Control de errores](https://cesguiro.es/doku.php?id=clase:daw:prog:errores) | [t05](t05) | `t05-ej1` … `t05-ej9` |
| [06 - Programación funcional](https://cesguiro.es/doku.php?id=clase:daw:prog:funcional) | [t06](t06) | `t06-ej1` … `t06-ej12` |

## Uso

Los del tema 01 son diagramas PlantUML (`.puml`): ábrelos en IntelliJ IDEA con el plugin
plantuml4idea. Los del 01.2 son texto.

A partir del tema 02 hace falta JDK 25. No hay paquetes ni Maven: entra en la carpeta del ejercicio y
ejecuta la clase que tiene el `main`.

```bash
cd t03.1/ej2b
java Main.java
```

Hazlo desde esa carpeta: algunos ejercicios del tema 05 leen ficheros que están en ella.
