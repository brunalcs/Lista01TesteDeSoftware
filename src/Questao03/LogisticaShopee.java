package Questao03;

public class LogisticaShopee {
	public double calcularFrete(double peso) {
		 if (peso <= 0) {
		 throw new IllegalArgumentException("Peso inválido");
		 } else if (peso <= 5) {
		 return 20.0;
		 } else if (peso <= 20) {
		 return 20.0 - ((peso - 5) * 5);
		 } else if (peso <= 50) {
		 return 100.0 + ((peso - 20) * 10);
		 } else {
		 throw new IllegalArgumentException("Peso excede o limite permitido");
		 }
	}

}
