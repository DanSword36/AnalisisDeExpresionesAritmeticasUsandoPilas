package token;

/**
 * Clase Token para representar elementos en expresiones aritméticas
 * Puede ser: constante numérica, variable, operador o paréntesis
 */
public class Token {
    private String valor;
    private TipoToken tipo;

    public Token(String valor, TipoToken tipo) {
        this.valor = valor;
        this.tipo = tipo;
    }

    // Getters
    public String getValor() {
        return valor;
    }

    public TipoToken getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return String.format("Token[%s, %s]", valor, tipo);
    }

    /**
     * Verifica si el token es un operador
     */
    public boolean esOperador() {
        return tipo == TipoToken.OPERADOR_ARITMETICO;
    }

    /**
     * Verifica si el token es un operando (constante o variable)
     */
    public boolean esOperando() {
        return tipo == TipoToken.CONSTANTE_NUMERICA ||
                tipo == TipoToken.VARIABLE_NUMERICA;
    }

    /**
     * Verifica si el token es un paréntesis de apertura
     */
    public boolean esParentesisApertura() {
        return tipo == TipoToken.PARENTESIS && "(".equals(valor);
    }

    /**
     * Verifica si el token es un paréntesis de cierre
     */
    public boolean esParentesisCierre() {
        return tipo == TipoToken.PARENTESIS && ")".equals(valor);
    }
}