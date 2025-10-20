import java.util.*;
import token.Token;
import analizador.AnalizadorExpresionesAvanzado;

/**
 * Clase principal con menú interactivo para el analizador de expresiones
 */
public class MainExpresionesAvanzadas {
    private static Scanner scanner = new Scanner(System.in);
    private static AnalizadorExpresionesAvanzado analizador = new AnalizadorExpresionesAvanzado();

    public static void main(String[] args) {
        System.out.println("=== ANALIZADOR AVANZADO DE EXPRESIONES ARITMÉTICAS ===");
        System.out.println("Soporta: constantes, variables, operadores (+, -, *, /, ^) y paréntesis");
        mostrarMenu();
    }

    private static void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Tokenizar expresión");
            System.out.println("2. Convertir infija a posfija");
            System.out.println("3. Evaluar expresión posfija");
            System.out.println("4. Verificar paréntesis balanceados");
            System.out.println("5. Demostración con ejemplos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1:
                        tokenizarExpresion();
                        break;
                    case 2:
                        convertirInfijaAPosfija();
                        break;
                    case 3:
                        evaluarExpresionPosfija();
                        break;
                    case 4:
                        verificarParentesis();
                        break;
                    case 5:
                        demostrarEjemplos();
                        break;
                    case 6:
                        System.out.println("¡Hasta luego!");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente nuevamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor ingrese un número válido.");
                scanner.nextLine(); // Limpiar entrada inválida
                opcion = 0;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                opcion = 0;
            }

        } while (opcion != 6);
    }

    private static void tokenizarExpresion() {
        System.out.print("\nIngrese expresión: ");
        String expresion = scanner.nextLine();

        try {
            List<Token> tokens = analizador.tokenizar(expresion);
            System.out.println("Tokens encontrados (" + tokens.size() + "):");
            for (int i = 0; i < tokens.size(); i++) {
                System.out.printf("  %2d: %s\n", i + 1, tokens.get(i));
            }
        } catch (Exception e) {
            System.out.println("Error al tokenizar: " + e.getMessage());
        }
    }

    private static void convertirInfijaAPosfija() {
        System.out.print("\nIngrese expresión infija: ");
        String expresion = scanner.nextLine();

        try {
            if (!analizador.parentesisBalanceados(expresion)) {
                System.out.println("Error: Los paréntesis no están balanceados");
                return;
            }

            List<Token> posfija = analizador.infijaAPosfija(expresion);
            System.out.print("Expresión posfija: ");
            for (Token token : posfija) {
                System.out.print(token.getValor() + " ");
            }
            System.out.println();

            // Mostrar detalles
            System.out.println("Detalles de la conversión:");
            List<Token> tokens = analizador.tokenizar(expresion);
            System.out.println("  Infija:  " + expresion);
            System.out.print("  Posfija: ");
            posfija.forEach(t -> System.out.print(t.getValor() + " "));
            System.out.println();

        } catch (Exception e) {
            System.out.println("Error al convertir: " + e.getMessage());
        }
    }

    private static void evaluarExpresionPosfija() {
        System.out.print("\nIngrese expresión posfija (solo constantes): ");
        String expresion = scanner.nextLine();

        try {
            List<Token> tokens = analizador.tokenizar(expresion);
            double resultado = analizador.evaluarPosfija(tokens);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("Error al evaluar: " + e.getMessage());
        }
    }

    private static void verificarParentesis() {
        System.out.print("\nIngrese expresión: ");
        String expresion = scanner.nextLine();

        boolean balanceados = analizador.parentesisBalanceados(expresion);
        System.out.println("Paréntesis balanceados: " + (balanceados ? "SÍ" : "NO"));

        if (!balanceados) {
            System.out.println("La expresión contiene paréntesis desbalanceados");
        }
    }

    private static void demostrarEjemplos() {
        System.out.println("\n--- DEMOSTRACIÓN CON EJEMPLOS ---");

        String[] ejemplos = {
                "3 + 4 * 2",
                "(3 + 4) * 2",
                "x + y * z",
                "a * (b + c) - d / 2",
                "2 ^ 3 + 4 * 5"
        };

        for (String ejemplo : ejemplos) {
            System.out.println("\nEjemplo: " + ejemplo);
            try {
                boolean balanceados = analizador.parentesisBalanceados(ejemplo);
                System.out.println("  Paréntesis balanceados: " + balanceados);

                List<Token> posfija = analizador.infijaAPosfija(ejemplo);
                System.out.print("  Notación posfija: ");
                posfija.forEach(t -> System.out.print(t.getValor() + " "));
                System.out.println();

            } catch (Exception e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }

        // Ejemplo de evaluación
        System.out.println("\n--- EVALUACIÓN DE EXPRESIÓN POSFIJA ---");
        String expresionEvaluacion = "3 4 2 * +"; // 3 + 4 * 2 = 11
        System.out.println("Expresión: " + expresionEvaluacion);
        try {
            List<Token> tokens = analizador.tokenizar(expresionEvaluacion);
            double resultado = analizador.evaluarPosfija(tokens);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}