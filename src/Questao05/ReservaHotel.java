package Questao05;



public class ReservaHotel {
	public double calcularValorHospedagem(int quantidadeDeDias, boolean altaTemporada) {
			
			if(quantidadeDeDias<=0) {
				throw new IllegalArgumentException("A quantidade de dias deve ser maior que zero!");
			}
			
			double valorDaDiaria;
			
			if(quantidadeDeDias<=3) {
				valorDaDiaria = 150.00;
			}
			else if(quantidadeDeDias>3 && quantidadeDeDias<=7) {
				valorDaDiaria = 130.00;
			}
			else {
				valorDaDiaria = 100.00;
			}
			
			double valorDaHospedagemTotal = valorDaDiaria*quantidadeDeDias;
			
			if(altaTemporada) {
				valorDaHospedagemTotal = valorDaHospedagemTotal*1.20;
			}
			
			return valorDaHospedagemTotal;
		}
}
