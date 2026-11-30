
/* CENTENO DOMINGUEZ EDGAR YAIR, RAMOS GUTIERREZ RODRIGO, RODRIGUEZ ROMERO ALEJANDRO */
package ManejoErrores;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class AnalizadorLexico {
    public static void main(String[] args) {
        System.out.println("CENTENO DOMINGUEZ EDGAR YAIR, RAMOS GUTIERREZ RODRIGO, RODRIGUEZ ROMERO ALEJANDRO");

        String rutaPrueba = "prueba_valida_a15.txt";
        // String rutaPrueba = "prueba_ciclo_a15.txt";
        // String rutaPrueba = "prueba_errores_a15.txt";

        try (Reader lector = new BufferedReader(new FileReader(rutaPrueba))) {
            System.out.println("Archivo analizado: " + rutaPrueba);
            System.out.println("-------------------------------------------------");

            cppLexer lexer = new cppLexer(lector);
            ParserJava parser = new ParserJava(lexer);
            parser.parse();

            TablaSimbolos tabla = parser.getTablaSimbolos();
            tabla.imprimir();

            CodigoIntermedio intermedio = tabla.getCodigoIntermedio();
            intermedio.imprimir();

            if (tabla.getErrores() == 0) {
                // Se obtiene la lista original sin alterar la actividad 14.
                Field campo = CodigoIntermedio.class.getDeclaredField("instrucciones");
                campo.setAccessible(true);

                @SuppressWarnings("unchecked")
                List<String> originales = new ArrayList<>(
                        (List<String>) campo.get(intermedio));

                List<String> optimizado =
                        OptimizadorCodigoIntermedio.optimizar(originales).instrucciones;

                try {
                    GeneradorCodigoEjecutable.generar(
                            optimizado, new File("salida_actividad15"));

                } catch (Exception errorGeneracion) {
                    System.err.println("No se genero el ejecutable: "
                            + errorGeneracion.getMessage());

                    System.err.println("Verifica que g++ este disponible "
                            + "y que el 3AC use instrucciones soportadas.");
                }

            } else {
                System.out.println("Generacion de ejecutable omitida: "
                        + "existen errores semanticos.");
            }

        } catch (Exception ex) {
            System.err.println("El analisis se detuvo: " + ex.getMessage());
        }

        System.out.println("-------------------------------------------------");
        System.out.println("CENTENO DOMINGUEZ EDGAR YAIR, RAMOS GUTIERREZ RODRIGO, RODRIGUEZ ROMERO ALEJANDRO");
    }
}
