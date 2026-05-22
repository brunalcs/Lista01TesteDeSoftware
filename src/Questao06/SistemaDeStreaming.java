package Questao06;

public class SistemaDeStreaming {
	public double calcularPlanoDeTelas(String plano, int quantidadeDeTelas) {
		
		if(quantidadeDeTelas<=0) {
			throw new IllegalArgumentException("A quantidade de telas deve ser maior que zero");
		}
		
		switch (plano.toLowerCase()) {
			
			case "basico":
				if(quantidadeDeTelas>1) {
					throw new IllegalArgumentException("Plano básico permite até 1 tela");
				}
				return 19.90;
			case "padrao":
				if(quantidadeDeTelas>2) {
					throw new IllegalArgumentException("Plano básico permite até 2 telas");
				}
				return 29.90;
			case "premium":
				if(quantidadeDeTelas>4) {
					throw new IllegalArgumentException("Plano básico permite até 4 telas");
				}
				return 49.90; 
			default:
				throw new IllegalArgumentException("Plano inválido");
		}
		
	}
}
