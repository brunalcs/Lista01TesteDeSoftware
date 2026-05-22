package Questao08;

public class SistemaDeDelivery {
	public double calcularTaxaEntrega(double distanciaKm) {
		 if (distanciaKm <= 0) {
		 throw new IllegalArgumentException();
		 }
		 if (distanciaKm <= 5) {
		 return 5.0;
		 }
		 if (distanciaKm <= 12) {
		 return 5.0 + (distanciaKm - 5) * 1.5;
		 }
		 return 18.0;
		}
}
