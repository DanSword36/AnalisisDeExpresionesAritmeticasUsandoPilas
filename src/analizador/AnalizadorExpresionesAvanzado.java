package analizador;

import token.Token;
import token.TipoToken;
import pila.PilaTokens;
import java.util.*;
import java.util.regex.Pattern;

/**
 * Analizador de expresiones aritméticas con soporte para los 4 tipos de tokens
 * Implementa el algoritmo shunting-yard de Dijkstra
 */
public class AnalizadorExpresionesAvanzado {
    private PilaTokens pilaOperadores;
    private Map<String, Integer> precedencia;
    private static final Pattern PATRON_NUMERO = Pattern.compile("^\\d+(\\.\\d+)?$");
    private static final Pattern PATRON_IDENTIFICADOR = Pattern.compile("^[a-zA-Z_][a-zA-Z0-9_]*$");

    public AnalizadorExpresionesAvanzado() {
        this.pilaOperadores = new PilaTokens();
        this.precedencia = new HashMap<>();
        inicializarPrecedencia();
    }

    private void inicializarPrecedencia() {
        precedencia.put("+", 1);
        precedencia.put("-", 1);
        precedencia.put("*", 2);
        precedencia.put("/", 2);
        precedencia.put("^", 3);
    }

    /**
     * Convierte una expresión infija a notación posfija (RPN)
     */
    public List<Token> infijaAPosfija(String expresion) {
        List<Token> salida = new ArrayList<>();
        pilaOperadores = new PilaTokens();

        List<Token> tokens = tokenizar(expresion);

        for (Token token : tokens) {
            switch (token.getTipo()) {
                case CONSTANTE_NUMERICA:
                case VARIABLE_NUMERICA:
                    salida.add(token);
                    break;

                case PARENTESIS:
                    if (token.esParentesisApertura()) {
                        pilaOperadores.push(token);
                    } else {
                        // Es ")" - vaciar hasta encontrar "("
                        while (!pilaOperadores.estaVacia() &&
                                !pilaOperadores.peek().esParentesisApertura()) {
                            salida.add(pilaOperadores.pop());
                        }
                        if (!pilaOperadores.estaVacia()) {
                            pilaOperadores.pop(); // Eliminar "("
                        }
                    }
                    break;

                case OPERADOR_ARITMETICO:
                    while (!pilaOperadores.estaVacia() &&
                            !pilaOperadores.peek().esParentesisApertura() &&
                            tieneMayorPrecedencia(pilaOperadores.peek().getValor(), token.getValor())) {
                        salida.add(pilaOperadores.pop());
                    }
                    pilaOperadores.push(token);
                    break;
            }
        }

        // Vaciar pila restante
        while (!pilaOperadores.estaVacia()) {
            salida.add(pilaOperadores.pop());
        }

        return salida;
    }

    /**
     * Convierte una expresión string en una lista de tokens
     */
    public List<Token> tokenizar(String expresion) {
        List<Token> tokens = new ArrayList<>();
        StringBuilder buffer = new StringBuilder();

        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);

            if (Character.isWhitespace(c)) {
                continue;
            }

            if (Character.isDigit(c) || c == '.') {
                // Es constante numérica
                buffer.setLength(0);
                while (i < expresion.length() &&
                        (Character.isDigit(expresion.charAt(i)) ||
                                expresion.charAt(i) == '.')) {
                    buffer.append(expresion.charAt(i));
                    i++;
                }
                i--; // Retroceder un paso

                String valor = buffer.toString();
                if (esNumeroValido(valor)) {
                    tokens.add(new Token(valor, TipoToken.CONSTANTE_NUMERICA));
                } else {
                    throw new IllegalArgumentException("Número inválido: " + valor);
                }

            } else if (Character.isLetter(c)) {
                // Es variable numérica
                buffer.setLength(0);
                while (i < expresion.length() &&
                        Character.isLetterOrDigit(expresion.charAt(i))) {
                    buffer.append(expresion.charAt(i));
                    i++;
                }
                i--; // Retroceder un paso

                String valor = buffer.toString();
                if (esIdentificadorValido(valor)) {
                    tokens.add(new Token(valor, TipoToken.VARIABLE_NUMERICA));
                } else {
                    throw new IllegalArgumentException("Identificador inválido: " + valor);
                }

            } else if (esOperador(String.valueOf(c))) {
                // Es operador aritmético
                tokens.add(new Token(String.valueOf(c), TipoToken.OPERADOR_ARITMETICO));

            } else if (c == '(' || c == ')') {
                // Es paréntesis
                tokens.add(new Token(String.valueOf(c), TipoToken.PARENTESIS));

            } else {
                throw new IllegalArgumentException("Carácter no reconocido: " + c);
            }
        }

        return tokens;
    }

    private boolean esNumeroValido(String str) {
        return PATRON_NUMERO.matcher(str).matches();
    }

    private boolean esIdentificadorValido(String str) {
        return PATRON_IDENTIFICADOR.matcher(str).matches();
    }

    private boolean esOperador(String c) {
        return precedencia.containsKey(c);
    }

    private boolean tieneMayorPrecedencia(String op1, String op2) {
        return precedencia.getOrDefault(op1, 0) >= precedencia.getOrDefault(op2, 0);
    }

    /**
     * Evalúa una expresión posfija (solo constantes numéricas)
     */
    public double evaluarPosfija(List<Token> expresionPosfija) {
        PilaTokens pilaEvaluacion = new PilaTokens();

        for (Token token : expresionPosfija) {
            if (token.getTipo() == TipoToken.CONSTANTE_NUMERICA) {
                pilaEvaluacion.push(token);
            } else if (token.esOperador()) {
                if (pilaEvaluacion.getTamaño() < 2) {
                    throw new IllegalArgumentException("Faltan operandos para el operador: " + token.getValor());
                }

                double operando2 = Double.parseDouble(pilaEvaluacion.pop().getValor());
                double operando1 = Double.parseDouble(pilaEvaluacion.pop().getValor());
                double resultado = realizarOperacion(operando1, operando2, token.getValor());

                pilaEvaluacion.push(new Token(String.valueOf(resultado),
                        TipoToken.CONSTANTE_NUMERICA));
            } else if (token.getTipo() == TipoToken.VARIABLE_NUMERICA) {
                throw new IllegalArgumentException("No se pueden evaluar variables: " + token.getValor());
            }
        }

        if (pilaEvaluacion.getTamaño() != 1) {
            throw new IllegalArgumentException("Expresión mal formada");
        }

        return Double.parseDouble(pilaEvaluacion.pop().getValor());
    }

    private double realizarOperacion(double a, double b, String operador) {
        switch (operador) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/":
                if (b == 0) throw new ArithmeticException("División por cero");
                return a / b;
            case "^": return Math.pow(a, b);
            default:
                throw new IllegalArgumentException("Operador no soportado: " + operador);
        }
    }

    /**
     * Verifica si los paréntesis están balanceados
     */
    public boolean parentesisBalanceados(String expresion) {
        PilaTokens pilaParentesis = new PilaTokens();

        try {
            List<Token> tokens = tokenizar(expresion);

            for (Token token : tokens) {
                if (token.esParentesisApertura()) {
                    pilaParentesis.push(token);
                } else if (token.esParentesisCierre()) {
                    if (pilaParentesis.estaVacia()) {
                        return false;
                    }
                    pilaParentesis.pop();
                }
            }

            return pilaParentesis.estaVacia();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Obtiene la precedencia de un operador
     */
    public int getPrecedencia(String operador) {
        return precedencia.getOrDefault(operador, 0);
    }
}