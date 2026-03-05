package handler;

import model.Priority;
import model.SupportRequest;

/**
 * Nivel 2: Maneja solicitudes de prioridad INTERMEDIATE.
 */
public class IntermediateSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getPriority() == Priority.INTERMEDIATE;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println("🔧 [Soporte Intermedio - Nivel 2] Procesando: " + request);
        System.out.println("   → Escalado y resuelto por el equipo técnico intermedio.");
    }
}