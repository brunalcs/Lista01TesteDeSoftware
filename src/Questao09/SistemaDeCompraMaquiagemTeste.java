package Questao09;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;


public class SistemaDeCompraMaquiagemTeste {
	//Classes Válidas
	@ParameterizedTest(name = "{index} => valorDaCompra={0}, valordoDescontoEsperado={1}")
	@CsvSource({
		//valor da compra até 100 -> desconto 0
		"50, 0.00",
		//valor da compra até 300 -> desconto de 10%
		"200, 20.00",
		//valor da compra até 500 -> desconto de 15%
		"400, 60.00",
		//valor da compra acima de 500 -> desconto de 20%
		"600, 120.00",
		
		//Valores Limites
		"99.9, 0.00", //abaixo do limite de 100.00
		"100, 0.00", //no limite de 100.00
		"100.1, 10.01", //acima do limite de 100.00
		
		"299.9,29.99", //abaixo do limite de 300.00
		"300, 30.00", //no limite de 300.00
		"300.1, 45.01", //acima do limite de 300.00
		
		
		"499.9, 74.98", //abaixo do limite de 500
		"500, 75.00", //no limite de 500
		"500.1, 100.02" //acima do limite de 500
	})
	
	public void calcularDescontoClassesVálidas(double valorDaCompra, double valorDoDesconto) {
		SistemaDeCompraMaquiagem compra = new SistemaDeCompraMaquiagem();
		
		assertEquals(valorDoDesconto, compra.calcularDesconto(valorDaCompra), 0.01);
	}
	
	//Classes Inválidas com valores limites
	
	@ParameterizedTest
	@ValueSource(doubles= {
			-0.1, //antes do limite zero
			0 //no limite zero
	})
	
	public void calcularDescontoClassesInválidas(double valorDaCompra) {
		SistemaDeCompraMaquiagem compra = new SistemaDeCompraMaquiagem();
		
		assertThrows(IllegalArgumentException.class, ()->
		compra.calcularDesconto(valorDaCompra));
	}
}
