package taller;

public interface Reembolsable {
	
	int DIAS_POLITICA_ESTANDAR = 30;
	
	public boolean reembolsar(double monto);
	
	default void mostrarPoliticaReembolso() {
	      System.out.println("Política estándar de devolución: " + DIAS_POLITICA_ESTANDAR + " días calendario.");
	}
	

}
