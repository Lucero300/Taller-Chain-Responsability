package handler;

import model.Priority;
import model.SupportRequest;

public class BasicSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getPriority() == Priority.BASIC;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println("✅ [Soporte Básico - Nivel 1] Procesando: " + request);
        System.out.println("   → Respondido por el equipo de soporte básico.");
    }
}
