
# Analizador de C++ — Actividad 14: Optimización de código intermedio

**Materia:** Traductores de Lenguajes  
**Lenguaje de implementación:** Java, JFlex y JavaCUP  
**Lenguaje analizado:** Subconjunto didáctico de C++ con algunas palabras reservadas en español

## Integrantes

- Centeno Domínguez Edgar Yair
- Ramos Gutiérrez Rodrigo
- Rodríguez Romero Alejandro

## Objetivo

Optimizar el código intermedio de tres direcciones (3AC) generado en las actividades anteriores, identificando y eliminando instrucciones inalcanzables, asignaciones innecesarias y cálculos repetidos, procurando conservar el resultado de las operaciones representadas.

## Funcionalidades de la actividad 14

### 1. Identificación de código inalcanzable

Se identifican instrucciones posteriores a saltos incondicionales `goto` o instrucciones `return` que no pueden ejecutarse secuencialmente antes de la siguiente etiqueta o límite estructural.

Las instrucciones alcanzables desde otras etiquetas se conservan.

### 2. Eliminación de variables sin uso

Se identifican asignaciones puras a temporales o variables locales cuyo valor no vuelve a utilizarse en el código intermedio.

No se eliminan instrucciones con efectos observables, como llamadas a métodos, creación de objetos o comprobaciones de división por cero.

### 3. Eliminación de cálculos repetidos

Se identifican expresiones que realizan la misma operación sobre los mismos operandos dentro de un bloque básico.

Cuando el resultado anterior continúa siendo válido, se reutiliza en lugar de calcular nuevamente la expresión.

Ejemplo:

```text
Original:
t1 = a + b
t2 = a + b
resultado = t2

Optimizado:
t1 = a + b
t2 = t1
resultado = t2
```

La optimización se limita a bloques básicos y se invalidan resultados cuando cambia uno de sus operandos.

### 4. Eliminación de asignaciones sobrescritas

Cuando una variable recibe un valor que se sobrescribe antes de cualquier lectura, se elimina la asignación anterior.

Ejemplo:

```text
Original:
x = 1
x = 2
return x

Optimizado:
x = 2
return x
```

### 5. Comparación del código original y optimizado

La consola muestra dos secciones:

- `CODIGO INTERMEDIO ORIGINAL (3AC)`
- `CODIGO INTERMEDIO OPTIMIZADO`

También presenta un resumen con el total original, el total optimizado, instrucciones eliminadas, operaciones reutilizadas y asignaciones retiradas.

## Archivos principales

| Archivo | Función |
|---|---|
| `src/ManejoErrores/OptimizadorCodigoIntermedio.java` | Implementación de las reglas de optimización. |
| `src/ManejoErrores/CodigoIntermedio.java` | Generación de 3AC y visualización de ambas versiones. |
| `src/ManejoErrores/TablaSimbolos.java` | Registro de símbolos y validaciones semánticas anteriores. |
| `src/ManejoErrores/ManejadorTipos.java` | Verificación de tipos en expresiones y asignaciones. |
| `src/ManejoErrores/cmasmas_lexico.cup` | Gramática original de la actividad 13, sin cambios. |
| `src/ManejoErrores/AnalizadorLexico.java` | Clase principal de ejecución, sin cambios. |

## Pruebas de la actividad 14

| Archivo | Resultado |
|---|---|
| `prueba_valida_a14.txt` | 13 símbolos, 0 errores, 55 instrucciones originales y 44 optimizadas. |
| `prueba_reglas_a14.txt` | 8 símbolos, 0 errores, 19 instrucciones originales y 15 optimizadas. |
| `prueba_errores_a14.txt` | 5 símbolos, 3 errores semánticos, 11 instrucciones originales y 11 optimizadas. |
| `prueba_valida_a13.txt` | Prueba de regresión: 14 símbolos, 0 errores, 109 instrucciones originales y 102 optimizadas. |

## Requisitos

- Apache NetBeans con soporte para Java y Ant.
- JDK compatible con `nbproject/project.properties`.
- Bibliotecas JFlex y JavaCUP incluidas en `lib/`.

Las pruebas de compilación se realizaron con OpenJDK 21. Si el proyecto tiene configurada una versión diferente de Java, debe emplearse una plataforma compatible.

## Compilación y ejecución

1. Abrir el proyecto en Apache NetBeans.
2. Crear `OptimizadorCodigoIntermedio.java` en el paquete `ManejoErrores`.
3. Sustituir `CodigoIntermedio.java` por la versión de la actividad 14.
4. Agregar los tres archivos nuevos de prueba en la raíz del proyecto.
5. Ejecutar **Clean and Build Project**.
6. Abrir `AnalizadorLexico.java`.
7. Modificar la variable `rutaPrueba` para seleccionar el archivo de prueba correspondiente.
8. Ejecutar la clase con **Shift + F6**.
9. Revisar la tabla de símbolos, el código intermedio original, el código optimizado y el resumen.

No es necesario volver a generar `ParserJava.java`, `sym.java` ni `cppLexer.java`, porque no se modificaron los archivos `.cup` o `.jflex`.

## Comprobación de resultados

Se realizaron pruebas de equivalencia sobre el método `calcular` utilizando seis combinaciones de argumentos.

Los valores de retorno de las instrucciones originales y optimizadas coincidieron en los seis casos probados.

También se confirmó que las validaciones semánticas de incompatibilidad de tipos, división entre cero y condiciones permanecen activas.

## Alcance

La optimización trabaja sobre la representación textual de código intermedio generada por este proyecto educativo.

No genera código ejecutable ni modifica la semántica del lenguaje C++ original.

La reutilización de cálculos se realiza dentro de bloques básicos y no constituye una optimización global de todos los caminos.

Las asignaciones eliminadas se consideran sin uso de acuerdo con las instrucciones presentes en el 3AC. El proyecto no realiza un análisis completo de efectos externos ni una demostración formal de equivalencia para todos los programas.

## Actividades anteriores

Se conserva el trabajo desarrollado:

- Actividad 8: Análisis sintáctico de métodos.
- Actividad 9: Tabla de símbolos.
- Actividad 10: Verificación semántica de tipos y expresiones.
- Actividad 11: Estructuras de control, métodos y clases.
- Actividad 12: Código intermedio de operaciones.
- Actividad 13: Código intermedio para control de flujo.
- Actividad 14: Optimización del código intermedio.
