package token;

/**
 * Enumeración que define los tipos de tokens posibles
 */
public enum TipoToken {
    CONSTANTE_NUMERICA,    // Ej: "3.14", "42", "100.5"
    VARIABLE_NUMERICA,     // Ej: "x", "y", "total", "valor1"
    OPERADOR_ARITMETICO,   // Ej: "+", "-", "*", "/", "^"
    PARENTESIS             // Ej: "(", ")"
}