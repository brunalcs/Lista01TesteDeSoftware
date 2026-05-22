package Questao04;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;



public class MicrocreditoServiceTeste {
	
	
	@ParameterizedTest(name = "{index} => renda={0}, tempo={1}, valorEsperado={2}")
	@CsvSource({
		 // Classes válidas com análise do valor limite em relação à renda

	    "999.9, 4, 2253.57",   // antes do limite de 1000
	    "1000, 4, 2253.57",    // no limite de 1000
	    "1000.1, 4, 6348.78",  // após o limite de 1000

	    "2999.9, 4, 6348.78",  // antes do limite de 3000
	    "3000, 4, 6348.78",    // no limite de 3000
	    "3000.1, 4, 14298.69", // após o limite de 3000


	    // Classes válidas com análise do valor limite em relação ao tempo

	    "1000, 0, 2539.51",    // no limite de 0 (sem desconto)
	    "1000, 0.1, 2539.51",  // após o limite de 0 (sem desconto)

	    "1000, 0.9, 2539.51",  // antes do limite de 1 ano
	    "1000, 1, 2392.36",    // no limite de 1 ano
	    "1000, 1.1, 2392.36",  // após o limite de 1 ano

	    "1000, 2.9, 2392.36",  // antes do limite de 3 anos
	    "1000, 3, 2392.36",    // no limite de 3 anos
	    "1000, 3.1, 2253.57"   // após o limite de 3 anos

		
	})
	
	void testeCalcularMontanteFinalClassesVálidas(double renda, double tempo, double valorEsperado) { 
		MicrocreditoService servico = new MicrocreditoService();
		
		assertEquals(valorEsperado,servico.calcularMontanteFinal(renda, tempo), 0.01);
	}
	
	
	@ParameterizedTest(name = "{index} => renda={0}, tempo={1}")
	@CsvSource({
		 // Classes inválidas com análise do valor limite em relação à renda
		"-0.1, 1", //antes do limite zero  
		"0, 1", //no limite zero 
		
		 // Classes inválidas com análise do valor limite em relação ao tempo
		"1000, -0.1" //antes do limite zero
	})
	
	void testeCalcularMontanteFinalClassesInválidas(double renda, double tempo) { 
		MicrocreditoService servico = new MicrocreditoService();
		
		 assertThrows(
			        IllegalArgumentException.class,
			        () -> servico.calcularMontanteFinal(renda,tempo)
			    );
	}
	
}
