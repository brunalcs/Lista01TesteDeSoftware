package Questao06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;



public class SistemaDeStreamingTeste {
	
	//Classes Válidas
	@ParameterizedTest(name = "{index} => Telas={0}, TipoDePlano={1}, ValorEsperado={2}")
	@CsvSource({
		"1, basico, 19.90", //plano básico = 1 tela
		"2, padrao, 29.90",  //plano padrao = até 2 telas
		"4, premium, 49.90",  //plano premium = até 4 telas 

	})
	
	public void testeCalcularValorPlanoDeTelasClassesVálidas(int telas, String tipoDePlano,double valorEsperado) {
		SistemaDeStreaming sistema = new SistemaDeStreaming();
		
		assertEquals(valorEsperado,sistema.calcularPlanoDeTelas(tipoDePlano, telas ));
	}
	
	//Classes Inválidas
	@ParameterizedTest(name = "{index} => Telas={0}, TipoDePlano={1}")
	@CsvSource({
		"2, basico", //Partição Inálida - >1
		"0, basico", //Partição Inálida - <=0
		"4, padrao", //Partição Inálida - >2
		"-1, padrao", //Partição Inálida - <=0
		"5, premium", //Partição Inálida - >4
		"-1, premium", //Partição Inálida - <=0
		"4, vip" //Partição Inálida - tipo de plano inválido
	})
	
	public void testeCalcularValorPlanoDeTelasClassesInvalidas(int telas, String tipoDePlano) {
		SistemaDeStreaming sistema = new SistemaDeStreaming();
		
		assertThrows(
		        IllegalArgumentException.class,
		        () -> sistema.calcularPlanoDeTelas(tipoDePlano, telas)
		    );
	}
}
