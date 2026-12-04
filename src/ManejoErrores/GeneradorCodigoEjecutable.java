
/* CENTENO DOMINGUEZ EDGAR YAIR, RAMOS GUTIERREZ RODRIGO, RODRIGUEZ ROMERO ALEJANDRO */
package ManejoErrores;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Genera C++ equivalente al 3AC entero y compila un ejecutable nativo con g++. */
public class GeneradorCodigoEjecutable {
    private static final Pattern ASIGNACION = Pattern.compile(
            "^([A-Za-z_][\\w.]*) = (.+)$");

    private static final Pattern ID = Pattern.compile(
            "[A-Za-z_][A-Za-z_0-9]*");

    private static final Pattern METODO = Pattern.compile(
            "^M_[A-Za-z_][\\w]*:$");

    private static final Pattern NUMERO = Pattern.compile(
            "-?[0-9]+(?:\\.[0-9]+)?");

    private static final Pattern BINARIA = Pattern.compile(
            "^([^ ]+) (\\+|-|\\*|/|%|==|!=|<=|>=|<|>|&&|\\|\\|) ([^ ]+)$");

    private static final Set<String> RESERVADAS =
            new LinkedHashSet<>(Arrays.asList(
                "verdadero", "falso", "return_value", "create",
                "if", "not", "goto"
            ));

    private static class Clase {
        String nombre;
        List<String> inicializacion = new ArrayList<>();
        Set<String> campos = new LinkedHashSet<>();
        List<Metodo> metodos = new ArrayList<>();
    }

    private static class Metodo {
        String nombre;
        Clase clase;
        List<String> instrucciones = new ArrayList<>();
        List<String> parametros = new ArrayList<>();
        Set<String> locales = new LinkedHashSet<>();
        Map<String, String> objetos = new LinkedHashMap<>();
    }

    private final List<String> codigo;
    private final Map<String, Clase> clases = new LinkedHashMap<>();
    private final Map<String, Metodo> metodos = new LinkedHashMap<>();
    private final Map<String, Integer> memorias = new LinkedHashMap<>();
    private final Map<String, Integer> etiquetas = new LinkedHashMap<>();

    private int siguienteMemoria = 0x2000;
    private int siguienteCodigo = 0x1000;

    private GeneradorCodigoEjecutable(List<String> codigo) {
        this.codigo = new ArrayList<>(codigo);
    }

    /** Genera archivos nativos en el directorio indicado; requiere g++ en PATH. */
    public static void generar(
            List<String> instrucciones, File carpeta) throws Exception {
        GeneradorCodigoEjecutable generador =
                new GeneradorCodigoEjecutable(instrucciones);
        generador.procesar(carpeta);
    }

    private void procesar(File carpeta) throws Exception {
        if (!carpeta.exists() && !carpeta.mkdirs()) {
            throw new IOException("No se pudo crear " + carpeta);
        }

        analizar();
        Metodo entrada = elegirEntrada();
        String fuente = construirFuente(entrada);

        File cpp = new File(carpeta, "codigo_final_a15.cpp");
        File asm = new File(carpeta, "codigo_final_a15.s");

        boolean windows = System.getProperty("os.name")
                .toLowerCase(Locale.ROOT).contains("win");

        File exe = new File(carpeta,
                windows ? "codigo_final_a15.exe" : "codigo_final_a15");

        File mapa = new File(carpeta, "tabla_direcciones_a15.txt");

        Files.write(cpp.toPath(), fuente.getBytes(StandardCharsets.UTF_8));
        Files.write(mapa.toPath(),
                mapaDirecciones().getBytes(StandardCharsets.UTF_8));

        System.out.println(
                "\n========== ACTIVIDAD 15: GENERACION DE CODIGO NATIVO ==========");

        System.out.println(
                "Procesador objetivo: x86-64 (compilador g++ del equipo)");

        System.out.println(
                "Archivo fuente traducido: " + cpp.getAbsolutePath());

        System.out.println(
                "Tabla de direcciones logicas: " + mapa.getAbsolutePath());

        System.out.println("SIMBOLO / DIRECCION LOGICA:");
        System.out.print(mapaDirecciones());

        System.out.println("\nGenerando ensamblador nativo:");

        ejecutarProceso(Arrays.asList(
                "g++", "-std=c++17", "-O1", "-S",
                cpp.getAbsolutePath(),
                "-o", asm.getAbsolutePath()), carpeta);

        System.out.println("Ensamblador: " + asm.getAbsolutePath());
        mostrarEnsamblador(asm);

        System.out.println("Creando ejecutable del sistema:");

        ejecutarProceso(Arrays.asList(
                "g++", "-std=c++17", "-O1",
                cpp.getAbsolutePath(),
                "-o", exe.getAbsolutePath()), carpeta);

        System.out.println("Ejecutable: " + exe.getAbsolutePath());

        System.out.println("\nPrueba de ejecucion real:");

        ejecutarProceso(
                Arrays.asList(exe.getAbsolutePath()), carpeta);

        System.out.println(
                "RESULTADO: ejecutable creado y ejecutado correctamente.");

        System.out.println(
                "==============================================================\n");
    }

    private void analizar() {
        Clase actual = null;
        Metodo metodo = null;

        for (String original : codigo) {
            String linea = original.trim();

            if (linea.startsWith("class ")) {
                if (actual != null) {
                    throw new IllegalArgumentException(
                            "Clase anidada no admitida: " + linea);
                }

                String nombre = linea.substring(6).trim();
                revisarNombre(nombre);

                actual = new Clase();
                actual.nombre = nombre;

                if (clases.put(nombre, actual) != null) {
                    throw new IllegalArgumentException(
                            "Clase repetida: " + nombre);
                }

            } else if (linea.startsWith("end_class ")) {
                if (actual == null || metodo != null) {
                    throw new IllegalArgumentException(
                            "Fin de clase inesperado");
                }
                actual = null;

            } else if (METODO.matcher(linea).matches()) {
                if (actual == null || metodo != null) {
                    throw new IllegalArgumentException(
                            "Metodo fuera de clase: " + linea);
                }

                metodo = new Metodo();
                metodo.nombre = linea.substring(
                        0, linea.length() - 1);
                metodo.clase = actual;
                actual.metodos.add(metodo);

                if (metodos.put(metodo.nombre, metodo) != null) {
                    throw new IllegalArgumentException(
                            "Metodo repetido: " + metodo.nombre);
                }

                registrarEtiqueta(metodo.nombre);

            } else if (linea.startsWith("end_method ")) {
                if (metodo == null ||
                        !linea.equals("end_method " + metodo.nombre)) {
                    throw new IllegalArgumentException(
                            "Fin de metodo incorrecto: " + linea);
                }
                metodo = null;

            } else if (metodo != null) {
                metodo.instrucciones.add(linea);

                if (linea.startsWith("parametro ")) {
                    String[] partes = linea.split(" ");

                    if (partes.length != 3 ||
                            !(partes[1].equals("int")
                            || partes[1].equals("bool"))) {
                        throw new IllegalArgumentException(
                                "Solo parametros int y bool en el ejecutable: "
                                + linea);
                    }

                    revisarNombre(partes[2]);
                    metodo.parametros.add(partes[2]);
                }

                if (linea.endsWith(":")) {
                    registrarEtiqueta(
                            linea.substring(0, linea.length() - 1));
                }

            } else if (actual != null) {
                actual.inicializacion.add(linea);

                Matcher m = ASIGNACION.matcher(linea);

                if (m.matches()
                        && !m.group(1).matches("t[0-9]+")) {
                    actual.campos.add(m.group(1));
                }

            } else if (!linea.isEmpty()) {
                throw new IllegalArgumentException(
                        "Instruccion fuera de una clase: " + linea);
            }
        }

        if (actual != null || metodo != null || clases.isEmpty()) {
            throw new IllegalArgumentException(
                    "3AC incompleto o sin clases");
        }

        for (Clase c : clases.values()) {
            for (String campo : c.campos) {
                memoria(c.nombre + "." + campo);
            }
        }

        for (Metodo m : metodos.values()) {
            m.locales.addAll(m.parametros);

            for (String l : m.instrucciones) {
                Matcher x = ASIGNACION.matcher(l);

                if (x.matches()
                        && x.group(2).startsWith("create ")) {
                    String tipo = x.group(2).substring(7).trim();

                    if (!clases.containsKey(tipo)) {
                        throw new IllegalArgumentException(
                                "Clase desconocida: " + tipo);
                    }

                    m.objetos.put(x.group(1), tipo);
                }
            }

            for (String l : m.instrucciones) {
                Matcher x = ASIGNACION.matcher(l);

                if (x.matches()
                        && !x.group(1).contains(".")
                        && !m.clase.campos.contains(x.group(1))) {

                    if (!m.objetos.containsKey(x.group(1))) {
                        m.locales.add(x.group(1));
                    }
                }
            }

            for (String l : m.locales) {
                memoria(m.nombre + "." + l);
            }

            for (String l : m.objetos.keySet()) {
                memoria(m.nombre + "." + l);
            }
        }
    }

    private Metodo elegirEntrada() {
        for (String nombre : Arrays.asList(
                "principal", "ejecutar", "probar")) {

            for (Metodo m : metodos.values()) {
                if (m.nombre.matches(
                        "M_[A-Za-z_][\\w]*_" + nombre + "_[0-9]+")
                        && m.parametros.isEmpty()) {
                    return m;
                }
            }
        }

        throw new IllegalArgumentException(
                "Se requiere un metodo sin parametros llamado "
                + "principal, ejecutar o probar como punto de entrada.");
    }

    private String construirFuente(Metodo entrada) {
        StringBuilder b = new StringBuilder();

        b.append(
                "// Codigo nativo generado desde 3AC; objetivo: compilador g++ x86-64.\n");
        b.append("#include <iostream>\n");
        b.append("#include <cstdlib>\n");
        b.append("#include <cstdint>\n\n");

        for (Clase c : clases.values()) {
            b.append("struct ").append(c.nombre).append(" {\n");

            for (String campo : c.campos) {
                b.append("    long long ")
                        .append(campo).append(" = 0;\n");
            }

            b.append("};\n");
        }

        b.append("\n");

        for (Clase c : clases.values()) {
            b.append("void inicializar_")
                    .append(c.nombre).append("(")
                    .append(c.nombre).append("* self);\n");
        }

        for (Metodo m : metodos.values()) {
            b.append(cabecera(m)).append(";\n");
        }

        b.append("\n");

        for (Clase c : clases.values()) {
            b.append("void inicializar_")
                    .append(c.nombre).append("(")
                    .append(c.nombre).append("* self) {\n");

            Set<String> temporales = new LinkedHashSet<>();

            for (String l : c.inicializacion) {
                Matcher x = ASIGNACION.matcher(l);

                if (x.matches()
                        && x.group(1).matches("t[0-9]+")) {
                    temporales.add(x.group(1));
                }
            }

            for (String t : temporales) {
                b.append("    long long ")
                        .append(t).append(" = 0;\n");
            }

            List<String> pendientes = new ArrayList<>();

            for (String l : c.inicializacion) {
                traducir(l, b, null, c,
                        temporales, new LinkedHashMap<>(), pendientes);
            }

            b.append("}\n\n");
        }

        for (Metodo m : metodos.values()) {
            b.append(cabecera(m)).append(" {\n");
            b.append("    long long __return_value = 0;\n");

            for (String var : m.locales) {
                if (!m.parametros.contains(var)) {
                    b.append("    long long ")
                            .append(var).append(" = 0;\n");
                }
            }

            for (Map.Entry<String, String> obj :
                    m.objetos.entrySet()) {
                b.append("    ")
                        .append(obj.getValue()).append(" ")
                        .append(obj.getKey()).append(";\n");
            }

            List<String> pendientes = new ArrayList<>();
            Map<String, String> receptores = new LinkedHashMap<>();

            for (String l : m.instrucciones) {
                traducir(l, b, m, m.clase,
                        m.locales, receptores, pendientes);
            }

            if (!pendientes.isEmpty() || !receptores.isEmpty()) {
                throw new IllegalArgumentException(
                        "Argumentos de llamada incompletos en "
                        + m.nombre);
            }

            b.append("    return 0;\n}\n\n");
        }

        b.append("int main() {\n");
        b.append("    ")
                .append(entrada.clase.nombre)
                .append(" instancia;\n");

        b.append("    inicializar_")
                .append(entrada.clase.nombre)
                .append("(&instancia);\n");

        b.append("    long long resultado = ")
                .append(entrada.nombre)
                .append("(&instancia);\n");

        b.append("    std::cout << \"RESULTADO DEL EJECUTABLE: \"")
                .append(" << resultado << std::endl;\n");

        b.append("    return 0;\n}\n");

        return b.toString();
    }

    private String cabecera(Metodo m) {
        StringBuilder b = new StringBuilder("long long ")
                .append(m.nombre)
                .append("(")
                .append(m.clase.nombre)
                .append("* self");

        for (String param : m.parametros) {
            b.append(", long long ").append(param);
        }

        return b.append(")").toString();
    }

    private void traducir(
            String linea,
            StringBuilder b,
            Metodo m,
            Clase c,
            Set<String> locales,
            Map<String, String> receptores,
            List<String> args) {

        if (linea.isEmpty() || linea.startsWith("parametro ")) {
            return;
        }

        if (linea.matches("L[0-9]+:")) {
            b.append("    ").append(linea).append(";\n");
            return;
        }

        if (linea.startsWith("goto ")) {
            b.append("    goto ")
                    .append(linea.substring(5)).append(";\n");
            return;
        }

        Matcher s = Pattern.compile(
                "if not ([^ ]+) goto (L[0-9]+)").matcher(linea);

        if (s.matches()) {
            b.append("    if (!(")
                    .append(op(s.group(1), m, c, locales))
                    .append(")) goto ")
                    .append(s.group(2)).append(";\n");
            return;
        }

        s = Pattern.compile(
                "if ([^ ]+) goto (L[0-9]+)").matcher(linea);

        if (s.matches()) {
            b.append("    if (")
                    .append(op(s.group(1), m, c, locales))
                    .append(") goto ")
                    .append(s.group(2)).append(";\n");
            return;
        }

        s = Pattern.compile(
                "if ([^ ]+) == ([^ ]+) goto (L[0-9]+)")
                .matcher(linea);

        if (s.matches()) {
            b.append("    if (")
                    .append(op(s.group(1), m, c, locales))
                    .append(" == ")
                    .append(op(s.group(2), m, c, locales))
                    .append(") goto ")
                    .append(s.group(3)).append(";\n");
            return;
        }

        s = Pattern.compile(
                "if ([^ ]+) == 0 then error \"Division por cero\"")
                .matcher(linea);

        if (s.matches()) {
            b.append("    if (")
                    .append(op(s.group(1), m, c, locales))
                    .append(" == 0) { ")
                    .append("std::cerr << \"Division por cero\" ")
                    .append("<< std::endl; std::exit(2); }\n");
            return;
        }

        if (linea.equals("print_end")) {
            b.append("    std::cout << std::endl;\n");
            return;
        }

        if (linea.startsWith("print ")) {
            String valor = linea.substring(6).trim();
            if (valor.startsWith("\"") && valor.endsWith("\"")) {
                b.append("    std::cout << ").append(valor).append(";\n");
            } else {
                b.append("    std::cout << ")
                        .append(op(valor, m, c, locales)).append(";\n");
            }
            return;
        }

        if (linea.equals("return")) {
            b.append("    return 0;\n");
            return;
        }

        if (linea.startsWith("return ")) {
            b.append("    return ")
                    .append(op(linea.substring(7), m, c, locales))
                    .append(";\n");
            return;
        }

        if (linea.startsWith("param_this ")) {
            if (m == null) {
                throw new IllegalArgumentException(
                        "param_this fuera de metodo");
            }

            receptores.put("objeto", linea.substring(11));
            return;
        }

        if (linea.startsWith("param ")) {
            args.add(op(linea.substring(6), m, c, locales));
            return;
        }

        s = Pattern.compile(
                "call (M_[A-Za-z_][\\w]*), ([0-9]+)")
                .matcher(linea);

        if (s.matches()) {
            Metodo llamado = metodos.get(s.group(1));

            if (llamado == null) {
                throw new IllegalArgumentException(
                        "Metodo sin definicion: " + s.group(1));
            }

            int n = Integer.parseInt(s.group(2));

            if (n != args.size()
                    || n != llamado.parametros.size()) {
                throw new IllegalArgumentException(
                        "Argumentos incorrectos en llamada " + linea);
            }

            String receptor = receptores.remove("objeto");
            String r;

            if (receptor == null) {
                if (m == null || m.clase != llamado.clase) {
                    throw new IllegalArgumentException(
                            "Falta objeto receptor para " + linea);
                }
                r = "self";

            } else if (receptor.equals("this")) {
                r = "self";

            } else {
                if (m == null
                        || !llamado.clase.nombre.equals(
                                m.objetos.get(receptor))) {
                    throw new IllegalArgumentException(
                            "Objeto receptor incorrecto: " + receptor);
                }

                r = "&" + receptor;
            }

            b.append("    __return_value = ")
                    .append(llamado.nombre).append("(").append(r);

            for (String a : args) {
                b.append(", ").append(a);
            }

            b.append(");\n");
            args.clear();
            return;
        }

        Matcher x = ASIGNACION.matcher(linea);

        if (x.matches()) {
            String destino = x.group(1);
            String rhs = x.group(2);

            if (rhs.startsWith("create ")) {
                if (m == null || !m.objetos.containsKey(destino)) {
                    throw new IllegalArgumentException(
                            "Objeto no declarado: " + linea);
                }

                b.append("    inicializar_")
                        .append(rhs.substring(7))
                        .append("(&")
                        .append(destino).append(");\n");
                return;
            }

            if (rhs.startsWith("\"") || rhs.contains(". ")) {
                throw new IllegalArgumentException(
                        "La generacion nativa de esta actividad "
                        + "admite solo int y bool: " + linea);
            }

            String valor = expr(rhs, m, c, locales);

            b.append("    ")
                    .append(op(destino, m, c, locales))
                    .append(" = ")
                    .append(valor).append(";\n");
            return;
        }

        throw new IllegalArgumentException(
                "Instruccion 3AC no admitida para codigo nativo: "
                + linea);
    }

    private String expr(
            String texto, Metodo m, Clase c, Set<String> locales) {

        Matcher bin = BINARIA.matcher(texto);

        if (bin.matches()) {
            return "("
                    + op(bin.group(1), m, c, locales)
                    + " " + bin.group(2) + " "
                    + op(bin.group(3), m, c, locales)
                    + ")";
        }

        if (texto.startsWith("!")) {
            return "(!"
                    + op(texto.substring(1), m, c, locales)
                    + ")";
        }

        return op(texto, m, c, locales);
    }

    private String op(
            String v, Metodo m, Clase c, Set<String> locales) {

        String nombre = v.trim();

        if (nombre.equals("verdadero")) return "1";
        if (nombre.equals("falso")) return "0";
        if (nombre.equals("return_value")) return "__return_value";

        if (NUMERO.matcher(nombre).matches()) {
            if (nombre.contains(".")) {
                throw new IllegalArgumentException(
                        "Solo numeros enteros en este backend: "
                        + nombre);
            }
            return nombre;
        }

        if (nombre.contains(".")) {
            String[] x = nombre.split("\\.", 2);

            if (m == null
                    || !m.objetos.containsKey(x[0])
                    || !clases.get(m.objetos.get(x[0]))
                            .campos.contains(x[1])) {
                throw new IllegalArgumentException(
                        "Acceso de atributo no soportado: "
                        + nombre);
            }

            return nombre;
        }

        revisarNombre(nombre);

        if (locales.contains(nombre)) return nombre;
        if (c.campos.contains(nombre)) return "self->" + nombre;

        throw new IllegalArgumentException(
                "Identificador sin ubicacion en 3AC: " + nombre);
    }

    private static void revisarNombre(String s) {
        if (!ID.matcher(s).matches() || RESERVADAS.contains(s)) {
            throw new IllegalArgumentException(
                    "Identificador no valido: " + s);
        }
    }

    private void memoria(String simbolo) {
        if (!memorias.containsKey(simbolo)) {
            memorias.put(simbolo, siguienteMemoria);
            siguienteMemoria += 8;
        }
    }

    private void registrarEtiqueta(String nombre) {
        if (!etiquetas.containsKey(nombre)) {
            etiquetas.put(nombre, siguienteCodigo);
            siguienteCodigo += 4;
        }
    }

    private String mapaDirecciones() {
        StringBuilder b = new StringBuilder(
                "DIRECCIONES LOGICAS (NO DIRECCIONES FISICAS DEL EJECUTABLE)\n");

        b.append("VARIABLE / TEMPORAL\tDIRECCION\n");

        for (Map.Entry<String, Integer> e :
                memorias.entrySet()) {

            b.append(e.getKey()).append('\t')
                    .append(String.format("0x%04X", e.getValue()))
                    .append('\n');
        }

        b.append("ETIQUETA / METODO\tDIRECCION\n");

        for (Map.Entry<String, Integer> e :
                etiquetas.entrySet()) {

            b.append(e.getKey()).append('\t')
                    .append(String.format("0x%04X", e.getValue()))
                    .append('\n');
        }

        return b.toString();
    }

    private static void mostrarEnsamblador(
            File archivo) throws IOException {

        System.out.println(
                "Muestra de instrucciones reales del procesador:");

        int mostradas = 0;

        for (String original : Files.readAllLines(
                archivo.toPath(), StandardCharsets.UTF_8)) {

            String linea = original.trim();

            if (linea.isEmpty()
                    || linea.startsWith(".")
                    || linea.startsWith("#")
                    || linea.endsWith(":")) {
                continue;
            }

            System.out.println("  " + linea);

            if (++mostradas >= 12) break;
        }
    }

    private static void ejecutarProceso(
            List<String> comando, File carpeta) throws Exception {

        ProcessBuilder pb = new ProcessBuilder(comando);
        pb.directory(carpeta);
        pb.redirectErrorStream(true);

        Process p;

        try {
            p = pb.start();
        } catch (IOException e) {
            throw new IOException(
                    "No se encontro g++. Instala un compilador C++ "
                    + "nativo y verifica 'g++ --version'.", e);
        }

        try (BufferedReader r = new BufferedReader(
                new InputStreamReader(
                        p.getInputStream(), StandardCharsets.UTF_8))) {

            String linea;

            while ((linea = r.readLine()) != null) {
                System.out.println(linea);
            }
        }

        int resultado = p.waitFor();

        if (resultado != 0) {
            throw new IOException(
                    "El comando fallo (codigo " + resultado + "): "
                    + String.join(" ", comando));
        }
    }
}
