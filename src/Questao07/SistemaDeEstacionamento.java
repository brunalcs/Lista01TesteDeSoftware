package Questao07;

public class SistemaDeEstacionamento {
	
	public double calcularValorDeEstacionamento(double horas) {
		
		if(horas<=0) {
			throw new IllegalArgumentException("A quantidade de horas deve ser maior a zero");
		}
		
		double valorExcedente;
		
		if(horas<=2) {
			return 12.00;
		}
		else if(horas>2 && horas<=5) {
			valorExcedente = (horas-2)*4.00;
			return 12.00+valorExcedente;
		}
		else if(horas>5 && horas<=12) {
			return 40.00;
		}
		else {
			return 60.00;
		}
	}
}
