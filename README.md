
# Analizador C++ — Actividad 15: Generación de código ejecutable

**Materia:** Traductores de Lenguajes  
**Implementación:** Java, JFlex y JavaCUP  
**Lenguaje de entrada:** Subconjunto didáctico de C++ con palabras reservadas en español  
**Procesador objetivo del generador nativo:** x86-64 mediante g++

## Integrantes

- Centeno Domínguez Edgar Yair
- Ramos Gutiérrez Rodrigo
- Rodríguez Romero Alejandro

## Objetivo

Transformar instrucciones de código intermedio optimizado (3AC) en un programa compilable, generar ensamblador del procesador objetivo y un archivo ejecutable del sistema operativo, y registrar las direcciones lógicas de sus símbolos y etiquetas.

## Cambios de la actividad 15

- `src/ManejoErrores/GeneradorCodigoEjecutable.java`: nueva clase que recibe 3AC optimizado, asigna direcciones lógicas, traduce las operaciones soportadas a C++ y utiliza g++ para obtener ensamblador nativo y ejecutable.
- `src/ManejoErrores/AnalizadorLexico.java`: continúa mostrando tabla de símbolos y 3AC original/optimizado; después invoca al generador nativo solamente cuando no se reportan errores semánticos.
- No se modifican la gramática `.cup`, JFlex, la tabla de símbolos, el optimizador ni las reglas semánticas de las actividades anteriores.

## Instrucciones de máquina y archivos obtenidos

El flujo de generación es:

1. Analizador léxico, sintáctico y semántico.
2. Código intermedio 3AC original y optimización de la actividad 14.
3. Traducción del 3AC compatible a `codigo_final_a15.cpp`.
4. Generación de `codigo_final_a15.s` con g++ (ensamblador real del procesador).
5. Compilación y enlace de `codigo_final_a15.exe` en Windows, o `codigo_final_a15` en Linux.
6. Ejecución del archivo resultante y visualización del valor de retorno.

Los archivos se guardan en `salida_actividad15/` dentro de la carpeta de trabajo del proyecto. La consola muestra los pasos, algunas instrucciones de ensamblador y el resultado de ejecutar el binario.

## Direcciones y tabla de símbolos

`salida_actividad15/tabla_direcciones_a15.txt` incluye direcciones **lógicas de referencia** para variables y etiquetas. Las variables se enumeran desde `0x2000` en intervalos de 8 bytes y las etiquetas desde `0x1000` en intervalos de 4.

Estas direcciones no deben confundirse con las direcciones físicas o virtuales definitivas asignadas por el enlazador y el sistema operativo; el código nativo real se encuentra en el ensamblador y en el ejecutable.

## Pruebas

- `prueba_valida_a15.txt`: operaciones enteras, llamada a método, parámetros, comparación, `si/sino` y retorno. Resultado esperado del ejecutable: **21**.
- `prueba_ciclo_a15.txt`: inicialización, ciclo `mientras`, comparación, incremento, salto y retorno. Resultado esperado: **4**.
- `prueba_errores_a15.txt`: asignación incompatible de `string` a `int`; debe aparecer un error semántico y no generarse un nuevo ejecutable.

## Requisitos

- Apache NetBeans con Java y Ant.
- El JDK compatible con las propiedades de compilación del proyecto.
- El compilador **g++ de 64 bits**, accesible desde la variable de entorno `PATH`.
  - Windows: g++ de MinGW-w64/MSYS2, correctamente configurado en el PATH del equipo.
  - Linux: g++ para x86-64.

Comprueba el compilador en una terminal con `g++ --version`. El proyecto Java puede funcionar sin g++, pero no podrá generar el archivo ejecutable nativo.

## Ejecución en NetBeans

1. Respaldar la actividad 14.
2. Crear `GeneradorCodigoEjecutable.java` y sustituir `AnalizadorLexico.java` con los archivos completos de la actividad 15.
3. Colocar los tres archivos de prueba junto a `build.xml`.
4. Ejecutar **Clean and Build Project**. No es necesario regenerar JFlex ni JavaCUP.
5. En `AnalizadorLexico.java`, seleccionar un archivo mediante `rutaPrueba`.
6. Ejecutar `AnalizadorLexico.java` con **Shift + F6**.
7. Revisar las secciones de tabla de símbolos, 3AC original, 3AC optimizado, direcciones, ensamblador y ejecución nativa.
8. Abrir `salida_actividad15` para comprobar físicamente los archivos generados.

## Alcance

La ruta nativa implementada traduce expresiones y variables **enteras y booleanas**, asignaciones, operaciones aritméticas y lógicas, saltos, etiquetas, retornos, llamadas con argumentos, parámetros, campos y creación básica de objetos.

Se necesita un método sin parámetros llamado `principal`, `ejecutar` o `probar` como punto de entrada.

Por seguridad y precisión, cuando el 3AC contiene instrucciones incompatibles con este backend (por ejemplo, valores decimales o cadenas), se informa del problema y no se presenta un ejecutable inválido como si fuera un éxito.

No se implementa la traducción completa de todo el estándar de C++, administración avanzada de memoria ni una arquitectura de procesador diferente a la elegida.

El ensamblador es creado por g++ a partir del C++ generado; **no se afirma que el archivo `.cpp` ni el mapa de direcciones sean por sí mismos código máquina**.
