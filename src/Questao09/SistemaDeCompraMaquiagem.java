package Questao09;

public class SistemaDeCompraMaquiagem {
	public double calcularDesconto(double valorCompra) {
		 if (valorCompra <= 0)
			 throw new IllegalArgumentException();
		 if (valorCompra <= 100)
			 return 0;
		 if (valorCompra <= 300)
			 return valorCompra * 0.10;
		 if (valorCompra <= 500)
			 return valorCompra * 0.15;
		 return valorCompra * 0.20;
		}

}
