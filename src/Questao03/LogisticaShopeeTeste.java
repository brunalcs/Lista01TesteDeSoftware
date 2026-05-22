package Questao03;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;



public class LogisticaShopeeTeste {
	
	//Classes Válidas
	@ParameterizedTest(name = "{index} => peso={0}, frete={1}")
	@CsvSource({
		"3, 20.00",  //Classe Válida - 0 < peso ≤ 5
		"15, 70.00", //Classe Válida - 5 < peso ≤ 20
		"45,200.00", //Classe Válida - 20 < peso ≤ 50
		
		//Valores Limites
		"0.1, 20.00",   // após o limite de 0
		"4.9, 20.00",   // antes do limite de 5
		"5, 20.00",   // no limite de 5
		"5.1, 20.50",   // após o limite de 5

		"19.9, 94.50",  // antes do limite de 20
		"20, 95.00",  // no limite de 20
		"20.1, 101.00", // após o limite de 20

		"49.9, 399.00", // antes do limite de 50
		"50, 400.00"  // no limite de 50
	})
	
	void testeCalcularFreteParticoesValidas(double peso, double freteEsperado) { 
		LogisticaShopee logistica = new LogisticaShopee();
		
		assertEquals(freteEsperado,logistica.calcularFrete(peso));
	}
	
	//Classes Inválidas
	@ParameterizedTest
	@ValueSource(doubles= 
		{-7, //Classe Inválida peso ≤ 0
		60,  //Classe Inválida - peso > 50
		//Valores Limites
		-0.1, // antes do limite de 0
		 0,  // no limite de 0
		 50.1 // após o limite de 50
		})
	

	void testeCalcularFreteParticoesInvalidas(double peso) {
		LogisticaShopee logistica = new LogisticaShopee();

	    assertThrows(
	        IllegalArgumentException.class,
	        () -> logistica.calcularFrete(peso)
	    );
	}

}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	

