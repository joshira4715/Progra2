package taller;

import java.util.Random;

public abstract class MetodoDePago {

    private final String idAuditoria;
    protected String titular;
    protected double saldoDisponible;

    private static int contadorGlobal = 0;

    static {
        contadorGlobal = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    {
        this.idAuditoria = generarIdAuditoria();
        contadorGlobal++;
        System.out.println("[TRAZABILIDAD] Instancia creada -> Correlativo global: "
                + contadorGlobal + " | ID Auditoría: " + this.idAuditoria);
    }

    public MetodoDePago(String titular, double saldoDisponible) {
        this.titular = titular;
        this.saldoDisponible = saldoDisponible;
    }

    private static String generarIdAuditoria() {
        String alfabeto = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder("AUD-");
        for (int i = 0; i < 8; i++) {
            sb.append(alfabeto.charAt(rnd.nextInt(alfabeto.length())));
        }
        return sb.toString();
    }

    public abstract boolean pagar(double monto);

    public boolean pagar(double monto, String divisa) {
        double tasa;
        switch (divisa.toUpperCase()) {
            case "EUR": tasa = 1.10; break;
            case "MXN": tasa = 0.055; break;
            default:    tasa = 1.00; break;
        }
        double montoUsd = monto * tasa;
        System.out.printf("[CONVERSIÓN] Divisa: %s | Tasa: %.4f | %.2f %s -> %.2f USD%n",
                divisa.toUpperCase(), tasa, monto, divisa.toUpperCase(), montoUsd);
        return pagar(montoUsd);
    }

    public String getIdAuditoria() { return idAuditoria; }
    public String getTitular() { return titular; }
    public double getSaldoDisponible() { return saldoDisponible; }
    public static int getContadorGlobal() { return contadorGlobal; }

    public void inspeccionarEstado() {
        System.out.printf("  -> ID: %s | Titular: %s | Saldo: %.2f USD%n",
                idAuditoria, titular, saldoDisponible);
    }
}
