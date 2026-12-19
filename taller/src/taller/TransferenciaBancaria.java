package taller;

public class TransferenciaBancaria extends MetodoDePago {

    private static final double COMISION_FIJA_BANCARIA = 1.50;

    public TransferenciaBancaria(String titular, double saldoDisponible) {
        super(titular, saldoDisponible);
    }

    @Override
    public boolean pagar(double monto) {
        if (monto <= 0.00) {
            System.out.printf("[RECHAZO] Monto inválido (%.2f). Debe ser > 0.00 USD.%n", monto);
            return false;
        }
        double costoTotal = monto + COMISION_FIJA_BANCARIA;
        if (saldoDisponible < costoTotal) {
            System.out.printf("[RECHAZO] Fondos insuficientes. Total: %.2f USD (Monto %.2f + Comisión %.2f) | Saldo: %.2f USD%n",
                    costoTotal, monto, COMISION_FIJA_BANCARIA, saldoDisponible);
            return false;
        }
        saldoDisponible -= costoTotal;
        System.out.printf("[APROBADO - TRANSFERENCIA] Monto: %.2f USD + Comisión: %.2f USD = Total: %.2f USD | Saldo restante: %.2f USD%n",
                monto, COMISION_FIJA_BANCARIA, costoTotal, saldoDisponible);
        return true;
    }
}
