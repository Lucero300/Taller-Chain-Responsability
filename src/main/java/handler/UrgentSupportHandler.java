package handler;

import model.Priority;
import model.SupportRequest;

public class UrgentSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getPriority() == Priority.URGENT;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println("🔴 [Soporte URGENTE - Nivel 4] Procesando: " + request);
        System.out.println("   → Escalado al CEO y equipo de crisis. Respuesta en < 15 min.");
    }
}
