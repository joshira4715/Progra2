package taller;

public class TarjetaCredito extends MetodoDePago implements Reembolsable {

    private double limiteCredito;

    public TarjetaCredito(String titular, double saldoDisponible, double limiteCredito) {
        super(titular, saldoDisponible);
        this.limiteCredito = limiteCredito;
    }

    public double getCapacidadTotalPago() {
        return saldoDisponible + limiteCredito;
    }

    @Override
    public boolean pagar(double monto) {
        if (monto <= 0.00) {
            System.out.printf("[RECHAZO] Monto inválido (%.2f). Debe ser > 0.00 USD.%n", monto);
            return false;
        }
        if (monto > getCapacidadTotalPago()) {
            System.out.printf("[RECHAZO] Límite superado. Capacidad: %.2f USD | Solicitado: %.2f USD%n",
                    getCapacidadTotalPago(), monto);
            return false;
        }
        saldoDisponible -= monto;
        System.out.printf("[APROBADO - TARJETA] Cargo: %.2f USD | Balance restante: %.2f USD%n",
                monto, saldoDisponible);
        return true;
    }

    @Override
    public boolean reembolsar(double monto) {
        if (monto <= 0.00) {
            System.out.printf("[RECHAZO] Reembolso inválido (%.2f). Debe ser > 0.00 USD.%n", monto);
            return false;
        }
        saldoDisponible += monto;
        System.out.printf("[COMPROBANTE REINTEGRO] Tarjeta %s | +%.2f USD | Saldo actualizado: %.2f USD%n",
                getIdAuditoria(), monto, saldoDisponible);
        return true;
    }
}
