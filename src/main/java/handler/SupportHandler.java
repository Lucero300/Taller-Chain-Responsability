package handler;

import model.SupportRequest;

/**
 * Clase base abstracta del patrón Chain of Responsibility.
 * Define la estructura común para todos los manejadores de soporte.
 */
public abstract class SupportHandler {

    // Referencia al siguiente manejador en la cadena (composición)
    private SupportHandler nextHandler;

    /**
     * Encadena el siguiente manejador y lo retorna para permitir llamadas fluidas.
     */
    public SupportHandler setNext(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    /**
     * Método template: decide si maneja la solicitud o la delega al siguiente.
     */
    public final void handle(SupportRequest request) {
        if (canHandle(request)) {
            process(request);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        } else {
            System.out.println("⚠ Ningún handler pudo procesar la solicitud: " + request);
        }
    }

    /**
     * Cada subclase indica si puede manejar este tipo de solicitud.
     */
    protected abstract boolean canHandle(SupportRequest request);

    /**
     * Lógica específica de procesamiento de cada nivel.
     */
    protected abstract void process(SupportRequest request);
}
