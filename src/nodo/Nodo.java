package nodo;

import token.Token;

/**
 * Clase Nodo para la pila de tokens
 * Implementa una estructura autorreferenciada para la lista enlazada
 */
public class Nodo {
    private Token token;
    private Nodo siguiente;

    public Nodo(Token token) {
        this.token = token;
        this.siguiente = null;
    }

    // Getters y Setters
    public Token getToken() {
        return token;
    }

    public void setToken(Token token) {
        this.token = token;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }

    @Override
    public String toString() {
        return "Nodo{" + token + "}";
    }
}