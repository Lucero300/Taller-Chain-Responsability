
package com.mycompany.tallercor;
import handler.*;
import model.Priority;
import model.SupportRequest;

public class Main {

    public static void main(String[] args) {

        SupportHandler basicHandler       = new BasicSupportHandler();
        SupportHandler intermediateHandler = new IntermediateSupportHandler();
        SupportHandler criticalHandler    = new CriticalSupportHandler();
        SupportHandler urgentHandler      = new UrgentSupportHandler(); 

        basicHandler
            .setNext(intermediateHandler)
            .setNext(criticalHandler)
            .setNext(urgentHandler);

        SupportRequest[] requests = {
            new SupportRequest("El usuario no puede iniciar sesión", Priority.BASIC),
            new SupportRequest("Error 500 en el módulo de pagos",   Priority.INTERMEDIATE),
            new SupportRequest("Base de datos caída en producción",  Priority.CRITICAL),
            new SupportRequest("Brecha de seguridad detectada",      Priority.URGENT)  
        };

        System.out.println("=== SISTEMA DE SOPORTE TÉCNICO - Chain of Responsibility ===\n");
        for (SupportRequest request : requests) {
            basicHandler.handle(request);
            System.out.println();
        }
    }
}
