
/* CENTENO DOMINGUEZ EDGAR YAIR, RAMOS GUTIERREZ RODRIGO, RODRIGUEZ ROMERO ALEJANDRO */
package ManejoErrores;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java_cup.runtime.Symbol;

public class AnalizadorLexico {
    public static void main(String[] args) {
        String integrantes = "CENTENO DOMINGUEZ EDGAR YAIR, RAMOS GUTIERREZ RODRIGO, RODRIGUEZ ROMERO ALEJANDRO";
        System.out.println(integrantes);

        String rutaPrueba = "prueba_final_piscina.txt";
        // String rutaPrueba = "prueba_final_errores.txt";

        try {
            System.out.println("\n======== FASE 1: ANALISIS LEXICO ========");
            int erroresLexicos;
            int cantidadTokens = 0;

            try (Reader lector = new BufferedReader(new FileReader(rutaPrueba))) {
                cppLexer lexico = new cppLexer(lector);
                Symbol token;
                while ((token = lexico.next_token()).sym != sym.EOF) {
                    String nombreToken = sym.terminalNames[token.sym];
                    System.out.printf("%-18s linea=%-3d columna=%-3d valor=%s%n",
                            nombreToken, token.left + 1, token.right + 1,
                            token.value == null ? "" : token.value);
                    cantidadTokens++;
                }
                erroresLexicos = lexico.getErroresLexicos();
            }

            System.out.println("Total tokens: " + cantidadTokens);
            System.out.println("Errores lexicos: " + erroresLexicos);
            System.out.println("\n======== FASE 2: ANALISIS SINTACTICO Y SEMANTICO ========");

            try (Reader lector = new BufferedReader(new FileReader(rutaPrueba))) {
                cppLexer lexer = new cppLexer(lector);
                ParserJava parser = new ParserJava(lexer);
                parser.parse();
                TablaSimbolos tabla = parser.getTablaSimbolos();

                System.out.println("Errores sintacticos: " + parser.getErroresSintacticos());
                System.out.println("\n======== FASE 3: TABLA DE SIMBOLOS ========");
                tabla.imprimir();

                CodigoIntermedio intermedio = tabla.getCodigoIntermedio();
                System.out.println("\n======== FASE 4: CODIGO INTERMEDIO Y OPTIMIZACION ========");
                intermedio.imprimir();

                if (erroresLexicos == 0 && parser.getErroresSintacticos() == 0
                        && tabla.getErrores() == 0) {
                    Field campo = CodigoIntermedio.class.getDeclaredField("instrucciones");
                    campo.setAccessible(true);
                    @SuppressWarnings("unchecked")
                    List<String> originales = new ArrayList<>(
                            (List<String>) campo.get(intermedio));
                    List<String> optimizado = OptimizadorCodigoIntermedio
                            .optimizar(originales).instrucciones;

                    System.out.println("\n======== FASE 5: CODIGO EJECUTABLE ========");
                    try {
                        GeneradorCodigoEjecutable.generar(
                                optimizado, new File("salida_proyecto_final"));
                    } catch (Exception ex) {
                        System.err.println("No se genero el ejecutable: " + ex.getMessage());
                    }
                } else {
                    System.out.println("Generacion nativa omitida por errores de analisis.");
                }
            }
        } catch (Exception ex) {
            System.err.println("El analisis se detuvo: " + ex.getMessage());
        }

        System.out.println("\n" + integrantes);
    }
}
