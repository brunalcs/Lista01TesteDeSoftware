package Questao07;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class SistemaDeEstacionamentoTeste {
	@ParameterizedTest(name = "{index} => horas={0}, valorEsperado={1}")
	@CsvSource({

	    // Critério de Funcionalidade
		
	    // Até 2 horas → valor fixo de R$ 12,00
	    "1, 12.00",
	    // Acima de 2 até 5 horas → acréscimo de R$ 4,00 por hora excedente
	    "4, 20.00",
	    // Acima de 5 até 12 horas → valor fixo de R$ 40,00
	    "8, 40.00",
	    // Acima de 12 horas → diária completa de R$ 60,00
	    "15, 60.00",


	    // Critério com Valor Limite
	    // Limite de 2 horas 
	    "0.1, 12.00",
	    "1.9, 12.00",
	    "2, 12.00",
	    "2.1, 12.40",
	    // Limite de 5 horas 
	    "4.9, 23.60",
	    "5, 24.00",
	    "5.1, 40.00",
	    // Limite de 12 horas 
	    "11.9, 40.00",
	    "12, 40.00",
	    "12.1, 60.00"

	})
	void testeCalcularValorEstacionamentoClassesValidas( double horas, double valorEsperado) {

	    SistemaDeEstacionamento estacionamento = new SistemaDeEstacionamento();

	    assertEquals(valorEsperado,estacionamento.calcularValorDeEstacionamento(horas),0.01);
	}
	
	@ParameterizedTest
	@ValueSource(doubles= {
			// Critério de Funcionalidade
			
		    // tempo igual ou menor que zero → deve lançar exceção
		    -5,
		    0,

		    // Critério de Valor Limite
		    // Limite de 0 horas 
		    -0.1
	})
	
	void testeCalcularValorEstacionamentoClassesInvalidas(double horas) {

	    SistemaDeEstacionamento estacionamento = new SistemaDeEstacionamento();

	    assertThrows(IllegalArgumentException.class, () -> estacionamento.calcularValorDeEstacionamento(horas));
	}
}