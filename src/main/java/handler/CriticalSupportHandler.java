package handler;

import model.Priority;
import model.SupportRequest;

public class CriticalSupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getPriority() == Priority.CRITICAL;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println("🚨 [Soporte Crítico - Nivel 3] Procesando: " + request);
        System.out.println("   → Atendido INMEDIATAMENTE por ingenieros senior.");
    }
}
