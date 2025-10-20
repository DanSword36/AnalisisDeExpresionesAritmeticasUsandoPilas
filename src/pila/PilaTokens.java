package pila;

import nodo.Nodo;
import token.Token;

/**
 * Implementación de pila para tokens de expresiones aritméticas
 * Sigue el principio LIFO (Last-In, First-Out)
 */
public class PilaTokens {
    private Nodo tope;
    private int tamaño;

    public PilaTokens() {
        this.tope = null;
        this.tamaño = 0;
    }

    /**
     * Verifica si la pila está vacía
     */
    public boolean estaVacia() {
        return tope == null;
    }

    /**
     * Obtiene el tamaño actual de la pila
     */
    public int getTamaño() {
        return tamaño;
    }

    /**
     * Inserta un token en el tope de la pila
     */
    public void push(Token token) {
        Nodo nuevoNodo = new Nodo(token);
        if (!estaVacia()) {
            nuevoNodo.setSiguiente(tope);
        }
        tope = nuevoNodo;
        tamaño++;
    }

    /**
     * Elimina y retorna el token del tope de la pila
     */
    public Token pop() {
        if (estaVacia()) {
            return null;
        }
        Token token = tope.getToken();
        tope = tope.getSiguiente();
        tamaño--;
        return token;
    }

    /**
     * Retorna el token del tope sin eliminarlo
     */
    public Token peek() {
        if (estaVacia()) {
            return null;
        }
        return tope.getToken();
    }

    /**
     * Muestra el contenido de la pila (para debugging)
     */
    public void mostrarPila() {
        if (estaVacia()) {
            System.out.println("Pila vacía");
            return;
        }

        Nodo actual = tope;
        System.out.print("Pila (tope → base): ");
        while (actual != null) {
            System.out.print(actual.getToken().getValor() + " ");
            actual = actual.getSiguiente();
        }
        System.out.println();
    }

    /**
     * Vacía completamente la pila
     */
    public void vaciar() {
        tope = null;
        tamaño = 0;
    }
}