
/* CENTENO DOMINGUEZ EDGAR YAIR, RAMOS GUTIERREZ RODRIGO, RODRIGUEZ ROMERO ALEJANDRO */
package ManejoErrores;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Optimizacion conservadora del codigo intermedio de la actividad 13. */
public class OptimizadorCodigoIntermedio {
    private static final Pattern ASIGNACION = Pattern.compile(
            "^([a-zA-Z_][\\w.]*) = (.+)$");

    private static final Pattern BINARIA = Pattern.compile(
            "^([a-zA-Z_][\\w.]*) (\\+|-|\\*|/|%|>=|<=|>|<|==|!=|&&|\\|\\|) ([a-zA-Z_][\\w.]*|[0-9]+(?:\\.[0-9]+)?)$");

    private static final Pattern IDENTIFICADOR = Pattern.compile(
            "[a-zA-Z_][\\w]*(?:\\.[a-zA-Z_][\\w]*)?");

    private static final Set<String> RESERVADAS = new HashSet<>(
            Arrays.asList(
                "if", "not", "goto", "then", "error", "return",
                "return_value", "call", "param", "param_this",
                "parametro", "create", "class", "end_class",
                "end_method", "int", "float", "double", "bool",
                "char", "string", "void", "verdadero", "falso"
            )
    );

    public static class Resultado {
        public final List<String> instrucciones;
        public final int originales;
        public final int inalcanzables;
        public final int redundantes;
        public final int asignacionesEliminadas;

        private Resultado(List<String> instrucciones,
                int originales, int inalcanzables,
                int redundantes, int asignacionesEliminadas) {
            this.instrucciones = instrucciones;
            this.originales = originales;
            this.inalcanzables = inalcanzables;
            this.redundantes = redundantes;
            this.asignacionesEliminadas = asignacionesEliminadas;
        }

        public void imprimir() {
            System.out.println(
                "\n================ CODIGO INTERMEDIO OPTIMIZADO ================");

            for (String linea : instrucciones) {
                System.out.println(linea);
            }

            System.out.println(
                "---------------- RESUMEN DE OPTIMIZACION ----------------");
            System.out.println("Instrucciones originales: " + originales);
            System.out.println(
                "Instrucciones optimizadas: " + instrucciones.size());
            System.out.println(
                "Instrucciones eliminadas: "
                + (originales - instrucciones.size()));
            System.out.println(
                "Instrucciones inalcanzables eliminadas: " + inalcanzables);
            System.out.println(
                "Calculos repetidos reutilizados: " + redundantes);
            System.out.println(
                "Asignaciones innecesarias eliminadas: "
                + asignacionesEliminadas);
            System.out.println(
                "========================================================\n");
        }
    }

    private OptimizadorCodigoIntermedio() {
    }

    public static Resultado optimizar(List<String> originales) {
        List<String> instrucciones = new ArrayList<>(originales);

        int inalcanzables = 0;
        int redundantes = 0;
        int eliminadas = 0;

        // Paso 1: eliminar instrucciones inalcanzables.
        boolean sinContinuacion = false;
        List<String> alcanzables = new ArrayList<>();

        for (String linea : instrucciones) {
            if (esEtiqueta(linea)
                    || linea.startsWith("end_method ")
                    || linea.startsWith("end_class ")
                    || linea.startsWith("class ")) {
                sinContinuacion = false;
            }

            if (sinContinuacion) {
                inalcanzables++;
                continue;
            }

            alcanzables.add(linea);

            if (linea.startsWith("goto ")
                    || linea.equals("return")
                    || linea.startsWith("return ")) {
                sinContinuacion = true;
            }
        }

        instrucciones = alcanzables;

        // Paso 2: detectar calculos identicos por bloque basico.
        Map<String, String> resultados = new HashMap<>();
        Map<String, Set<String>> dependencias = new HashMap<>();
        List<String> sinRepetidos = new ArrayList<>();

        for (String linea : instrucciones) {
            if (esBarrera(linea)) {
                resultados.clear();
                dependencias.clear();
                sinRepetidos.add(linea);
                continue;
            }

            Matcher asignacion = ASIGNACION.matcher(linea);

            if (!asignacion.matches()) {
                sinRepetidos.add(linea);
                continue;
            }

            String destino = asignacion.group(1);
            String derecha = asignacion.group(2);

            resultados.entrySet().removeIf(e ->
                    destino.equals(e.getValue())
                    || dependencias.get(e.getKey()).contains(destino));

            dependencias.keySet().retainAll(resultados.keySet());

            Matcher operacion = BINARIA.matcher(derecha);

            if (esTemporal(destino)
                    && operacion.matches()
                    && !"/".equals(operacion.group(2))
                    && !"%".equals(operacion.group(2))) {

                String clave = derecha;
                String anterior = resultados.get(clave);

                if (anterior != null) {
                    sinRepetidos.add(destino + " = " + anterior);
                    redundantes++;
                } else {
                    resultados.put(clave, destino);
                    dependencias.put(clave,
                            new HashSet<>(Arrays.asList(
                                    operacion.group(1),
                                    operacion.group(3))));

                    sinRepetidos.add(linea);
                }
            } else {
                sinRepetidos.add(linea);
            }
        }

        instrucciones = sinRepetidos;

        // Paso 3: eliminar asignaciones sin lectura posterior.
        for (int vuelta = 0; vuelta < 12; vuelta++) {
            Set<String> usadas = new HashSet<>();
            Set<String> atributos = identificarAtributos(instrucciones);
            Set<String> parametros = identificarParametros(instrucciones);

            for (String linea : instrucciones) {
                usadas.addAll(lecturas(linea));
            }

            boolean dentroMetodo = false;
            boolean cambio = false;
            List<String> filtradas = new ArrayList<>();

            for (String linea : instrucciones) {
                if (esEtiquetaMetodo(linea)) {
                    dentroMetodo = true;
                }

                if (linea.startsWith("end_method ")) {
                    dentroMetodo = false;
                }

                Matcher asignacion = ASIGNACION.matcher(linea);

                if (asignacion.matches()) {
                    String destino = asignacion.group(1);
                    String valor = asignacion.group(2);

                    boolean local = dentroMetodo
                            && !atributos.contains(destino)
                            && !parametros.contains(destino)
                            && !destino.contains(".");

                    if ((esTemporal(destino) || local)
                            && !usadas.contains(destino)
                            && esPura(valor)) {
                        eliminadas++;
                        cambio = true;
                        continue;
                    }
                }

                filtradas.add(linea);
            }

            instrucciones = filtradas;

            if (!cambio) {
                break;
            }
        }

        // Paso 4: eliminar valores sobrescritos antes de ser leidos.
        List<String> sinSobrescrituras = new ArrayList<>();
        List<String> bloque = new ArrayList<>();

        for (String linea : instrucciones) {
            if (esBarrera(linea)) {
                eliminadas += limpiarSobrescrituras(
                        bloque, sinSobrescrituras);
                bloque.clear();
                sinSobrescrituras.add(linea);
            } else {
                bloque.add(linea);
            }
        }

        eliminadas += limpiarSobrescrituras(
                bloque, sinSobrescrituras);

        // Paso 5: retirar temporales que quedaron sin uso.
        instrucciones = sinSobrescrituras;

        for (int vuelta = 0; vuelta < 12; vuelta++) {
            Set<String> usadas = new HashSet<>();
            Set<String> atributos = identificarAtributos(instrucciones);
            Set<String> parametros = identificarParametros(instrucciones);

            for (String linea : instrucciones) {
                usadas.addAll(lecturas(linea));
            }

            List<String> filtradas = new ArrayList<>();
            boolean dentroMetodo = false;
            boolean cambio = false;

            for (String linea : instrucciones) {
                if (esEtiquetaMetodo(linea)) {
                    dentroMetodo = true;
                }

                if (linea.startsWith("end_method ")) {
                    dentroMetodo = false;
                }

                Matcher m = ASIGNACION.matcher(linea);

                if (m.matches()) {
                    String destino = m.group(1);

                    boolean local = dentroMetodo
                            && !atributos.contains(destino)
                            && !parametros.contains(destino)
                            && !destino.contains(".");

                    if ((esTemporal(destino) || local)
                            && !usadas.contains(destino)
                            && esPura(m.group(2))) {
                        eliminadas++;
                        cambio = true;
                        continue;
                    }
                }

                filtradas.add(linea);
            }

            instrucciones = filtradas;

            if (!cambio) {
                break;
            }
        }

        return new Resultado(instrucciones, originales.size(),
                inalcanzables, redundantes, eliminadas);
    }

    private static int limpiarSobrescrituras(
            List<String> bloque, List<String> salida) {

        Set<String> leidas = new HashSet<>();
        Set<String> escritas = new HashSet<>();
        List<String> reves = new ArrayList<>();
        int eliminadas = 0;

        for (int i = bloque.size() - 1; i >= 0; i--) {
            String linea = bloque.get(i);
            Matcher m = ASIGNACION.matcher(linea);

            if (m.matches()) {
                String destino = m.group(1);

                if (escritas.contains(destino)
                        && !leidas.contains(destino)
                        && esPura(m.group(2))) {
                    eliminadas++;
                    continue;
                }

                leidas.remove(destino);
                escritas.add(destino);
            }

            leidas.addAll(lecturas(linea));
            reves.add(linea);
        }

        for (int i = reves.size() - 1; i >= 0; i--) {
            salida.add(reves.get(i));
        }

        return eliminadas;
    }

    private static Set<String> identificarAtributos(
            List<String> lineas) {

        Set<String> atributos = new HashSet<>();
        boolean dentroMetodo = false;

        for (String linea : lineas) {
            if (esEtiquetaMetodo(linea)) {
                dentroMetodo = true;
            }

            if (linea.startsWith("end_method ")) {
                dentroMetodo = false;
            }

            Matcher m = ASIGNACION.matcher(linea);

            if (!dentroMetodo && m.matches()
                    && !esTemporal(m.group(1))) {
                atributos.add(m.group(1));
            }
        }

        return atributos;
    }

    private static Set<String> identificarParametros(
            List<String> lineas) {

        Set<String> parametros = new HashSet<>();

        for (String linea : lineas) {
            if (linea.startsWith("parametro ")) {
                String[] partes = linea.split(" ");

                if (partes.length == 3) {
                    parametros.add(partes[2]);
                }
            }
        }

        return parametros;
    }

    private static boolean esTemporal(String nombre) {
        return nombre.matches("t[0-9]+");
    }

    private static boolean esEtiqueta(String linea) {
        return linea.endsWith(":")
                && !linea.startsWith("if ");
    }

    private static boolean esEtiquetaMetodo(String linea) {
        return linea.startsWith("M_")
                && linea.endsWith(":");
    }

    private static boolean esBarrera(String linea) {
        return esEtiqueta(linea)
                || linea.startsWith("goto ")
                || linea.startsWith("if ")
                || linea.startsWith("call ")
                || linea.startsWith("param ")
                || linea.startsWith("param_this ")
                || linea.startsWith("return")
                || linea.startsWith("class ")
                || linea.startsWith("end_class ")
                || linea.startsWith("end_method ")
                || linea.contains(" = create ");
    }

    private static boolean esPura(String rhs) {
        return !rhs.contains(" = create ")
                && !rhs.startsWith("create ")
                && !rhs.contains(" / ")
                && !rhs.contains(" % ");
    }

    private static Set<String> lecturas(String linea) {
        Set<String> nombres = new LinkedHashSet<>();
        String texto = linea;

        Matcher m = ASIGNACION.matcher(linea);

        if (m.matches()) {
            texto = m.group(2);
        } else if (linea.startsWith("parametro ")
                || linea.startsWith("class ")
                || linea.startsWith("end_class ")
                || linea.startsWith("end_method ")
                || linea.startsWith("call ")
                || linea.startsWith("goto ")
                || esEtiqueta(linea)) {
            return nombres;
        }

        // Omitir palabras que pertenecen a cadenas de texto.
        texto = texto.replaceAll(
                "\"(?:\\\\.|[^\"])*\"", " ");

        Matcher palabras = IDENTIFICADOR.matcher(texto);

        while (palabras.find()) {
            String palabra = palabras.group();

            if (!RESERVADAS.contains(palabra)
                    && !palabra.matches("L[0-9]+")
                    && !palabra.startsWith("M_")
                    && !palabra.matches("[0-9]+")) {
                nombres.add(palabra);
            }
        }

        return nombres;
    }
}
