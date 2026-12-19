package taller;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== 1. ACTIVACIÓN Y REGISTRO ===");
        List<MetodoDePago> metodos = new ArrayList<>();
        metodos.add(new TarjetaCredito("Ana Pérez", 500.00, 1000.00));
        metodos.add(new TransferenciaBancaria("Luis Gómez", 800.00));

        System.out.println("\n=== 2. TRANSACCIONES UNIFORMES EN USD ===");
        for (MetodoDePago m : metodos) {
            System.out.println("-- " + m.getClass().getSimpleName());
            m.pagar(200.00);
        }

        System.out.println("\n=== 3. TRANSACCIÓN MULTIMONEDA ===");
        metodos.get(0).pagar(100.00, "EUR");

        System.out.println("\n=== 4. INSPECCIÓN DINÁMICA DE CAPACIDADES ===");
        for (MetodoDePago m : metodos) {
            System.out.println("-- Evaluando: " + m.getIdAuditoria() + " (" + m.getClass().getSimpleName() + ")");
            if (m instanceof Reembolsable) {
                Reembolsable r = (Reembolsable) m;
                r.mostrarPoliticaReembolso();
                r.reembolsar(50.00);
            } else {
                System.out.println("  [NOTIFICACIÓN] El método seleccionado carece de facultades de reversión dentro de la pasarela.");
            }
        }

        System.out.println("\n=== ESTADO FINAL ===");
        for (MetodoDePago m : metodos) {
            m.inspeccionarEstado();
        }
        System.out.println("Total de instrumentos generados: " + MetodoDePago.getContadorGlobal());
    }
}