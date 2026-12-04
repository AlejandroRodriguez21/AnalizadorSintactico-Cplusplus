
# Proyecto final — Traductores de Lenguajes

## Compilador de un subconjunto de C++: presupuesto de impermeabilización

**Materia:** Traductores de Lenguajes  
**Implementación:** Java, JFlex y JavaCUP  
**Lenguaje analizado:** Subconjunto educativo de C++  
**Proyecto:** Presentación final del compilador

## Integrantes

- Centeno Domínguez Edgar Yair
- Ramos Gutiérrez Rodrigo
- Rodríguez Romero Alejandro

## Objetivo

Demostrar el funcionamiento integrado de las fases de análisis y síntesis de un compilador mediante un programa que calcule el presupuesto de impermeabilización de una piscina rectangular.

Se comprueban la identificación de tokens, el reconocimiento gramatical, las validaciones semánticas, la tabla de símbolos, la gestión de errores, la generación de código intermedio, su optimización y la generación de un ejecutable nativo.

## Problema resuelto

Se requiere impermeabilizar una piscina de 30 metros de largo, 10 metros de ancho y 2 metros de profundidad.

Datos:
- Rendimiento: 2 m² por litro considerando dos manos.
- Capacidad de cada cubeta: 20 litros.
- Precio de una cubeta: $4,500 MXN.
- Promoción: por cada 5 cubetas se pagan 4.
- Mano de obra: $100 MXN por m².

Resultados:
- Área del fondo: 300 m².
- Área de muros: 160 m².
- Área total: 460 m².
- Impermeabilizante: 230 litros.
- Cubetas necesarias: 12.
- Cubetas pagadas: 10.
- Costo de material: $45,000 MXN.
- Costo de mano de obra: $46,000 MXN.
- Presupuesto total: $91,000 MXN.

El cálculo utiliza exclusivamente valores inicializados en el código. No solicita información por teclado.

## Estructura del programa de prueba

El archivo `prueba_final_piscina.txt` contiene la clase `PresupuestoPiscina` y los métodos:

- `calcularPresupuesto`: recibe nueve parámetros, realiza los cálculos, imprime el desglose y retorna el presupuesto total.
- `principal`: inicializa los datos, llama a `calcularPresupuesto` y devuelve el resultado.

La sintaxis está adaptada a las reglas del analizador. Se utilizan `class`, `int`, `escribir` y `retornar`.

## Fases implementadas

### 1. Análisis léxico

El analizador JFlex identifica tokens tales como:
- Palabras reservadas.
- Tipos de datos.
- Identificadores.
- Constantes enteras.
- Cadenas.
- Operadores.
- Signos de puntuación.

La consola presenta cada token con línea, columna y valor, además del total y los errores léxicos.

### 2. Análisis sintáctico

JavaCUP comprueba la estructura de las clases, métodos, parámetros, declaraciones, operaciones, llamadas, instrucciones de escritura y retorno.

La gramática mantiene reglas de recuperación de errores sintácticos.

### 3. Análisis semántico

Se verifican:
- Declaraciones y ámbitos.
- Convenciones de identificadores.
- Compatibilidad de tipos.
- Inicializaciones.
- Llamadas a métodos y número y tipos de argumentos.
- Tipos de retorno.
- Uso de identificadores declarados.

El análisis final presenta el total de errores.

### 4. Tabla de símbolos

Se conservan los registros de clase, métodos, parámetros y variables, con categoría, tipo, valor textual, ámbito, acceso, línea, columna y token.

### 5. Código intermedio

La clase `CodigoIntermedio` genera instrucciones de tres direcciones, temporales, llamadas, parámetros y retornos.

La salida de `escribir` se representa mediante instrucciones `print` y `print_end`.

### 6. Optimización

`OptimizadorCodigoIntermedio` conserva la implementación anterior para detectar instrucciones inalcanzables, asignaciones innecesarias y cálculos repetidos.

La consola presenta el 3AC original, el optimizado y los contadores de cada uno.

### 7. Generación de ejecutable

`GeneradorCodigoEjecutable` transforma las instrucciones compatibles a un archivo C++ generado, que posteriormente compila con `g++`.

Se generan:
- `codigo_final_a15.cpp`
- `codigo_final_a15.s`
- `codigo_final_a15.exe` en Windows
- `tabla_direcciones_a15.txt`

Las direcciones de la tabla son referencias lógicas y no direcciones físicas o virtuales definitivas.

El ejecutable imprime el detalle del presupuesto y su resultado final.

## Archivos principales

| Archivo | Función |
|---|---|
| `java_cmasmas.jflex` | Reglas del analizador léxico |
| `cmasmas_lexico.cup` | Gramática y acciones semánticas |
| `cppLexer.java` | Lexer generado por JFlex |
| `ParserJava.java` | Parser generado por JavaCUP |
| `sym.java` | Tokens generados por JavaCUP |
| `TablaSimbolos.java` | Registro de identificadores y validaciones |
| `ManejadorTipos.java` | Compatibilidad de tipos |
| `CodigoIntermedio.java` | Generación de código de tres direcciones |
| `OptimizadorCodigoIntermedio.java` | Optimización del 3AC |
| `GeneradorCodigoEjecutable.java` | Traducción y compilación nativa |
| `AnalizadorLexico.java` | Clase principal |
| `prueba_final_piscina.txt` | Caso de prueba válido |
| `prueba_final_errores.txt` | Caso de prueba semánticamente incorrecto |

## Requisitos

- Apache NetBeans con soporte Java y Ant.
- JDK compatible con la configuración del proyecto.
- JavaCUP y JFlex, cuyas bibliotecas están incluidas en `lib/`.
- Compilador `g++` compatible con el sistema, accesible desde PATH.

Las pruebas de esta versión se realizaron con OpenJDK 21 y g++ sobre Linux. En Windows debe comprobarse el funcionamiento del compilador de MinGW-w64.

## Compilar en NetBeans

1. Abrir la carpeta del proyecto.
2. Guardar los archivos Java modificados y la gramática CUP.
3. Ejecutar `GeneradorCupSintantico.java` con Shift + F6.
4. Confirmar que se regeneraron `ParserJava.java` y `sym.java`.
5. Ejecutar Clean and Build Project.
6. Abrir `AnalizadorLexico.java`.
7. Dejar activa `prueba_final_piscina.txt`.
8. Ejecutar con Shift + F6.
9. Revisar las fases de análisis y síntesis en la consola.
10. Abrir la carpeta `salida_proyecto_final` para verificar los archivos generados.

No es necesario regenerar JFlex porque su especificación no fue modificada.

## Pruebas verificadas

### Prueba válida: presupuesto

- 279 tokens.
- 0 errores léxicos.
- 0 errores sintácticos.
- 33 símbolos registrados.
- 0 errores semánticos.
- 110 instrucciones 3AC originales.
- 110 instrucciones 3AC optimizadas.
- Resultado nativo: 91000.

### Prueba inválida

El archivo `prueba_final_errores.txt` contiene:
- Una asignación de `string` a `int`.
- El uso de un identificador no declarado.

Resultado:
- 2 errores semánticos.
- Generación del ejecutable omitida.

### Regresión

El programa válido de la actividad 15 continúa devolviendo 21.

Una prueba de la actividad 14 pasó de 57 a 48 instrucciones en esta ejecución, sin errores léxicos, sintácticos o semánticos. Esta prueba confirma que la etapa de optimización sigue activa.

## Alcance

El compilador analiza un subconjunto didáctico de C++, no el lenguaje completo.

La generación ejecutable utiliza operaciones enteras y booleanas. Las cadenas de texto se admiten como literales en las instrucciones de escritura, pero no se implementa un sistema nativo completo de variables `string`.

Las instrucciones `escribir` permiten mostrar el desglose en el ejecutable.

Los archivos generados no sustituyen las pruebas de validación sintáctica y semántica.

## Entrega

El reporte final reúne la descripción del programa, las fases del compilador, los resultados de ejecución, evidencias y el enlace del video explicativo.

Los cambios del código fuente se publican en el repositorio GitHub del equipo.
