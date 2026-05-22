package Questao05;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


public class ReservaHotelTeste {
	
	//Classes Válidas com Valor limite
	@ParameterizedTest(name = "{index} => dias={0}, altaTemporada={1}, valorEsperado={2}")
	@CsvSource({
		"2, false, 300.00", // antes do limite de 3 dias
	    "3, true, 540.00",  // no limite de 3 dias
	    "4, false, 520.00", // após o limite de 3 dias

	    "6, true, 936.00",  // antes do limite de 7 dias
	    "7, false, 910.00", // no limite de 7 dias
	    "8, false, 800.00"  // após o limite de 7 dias
	})
	
	public void testeCalcularValorHospedagemClassesValidas(int dias, boolean altaTemporada,double valorEsperado) {
		ReservaHotel reserva = new ReservaHotel();
		
		assertEquals(valorEsperado,reserva.calcularValorHospedagem(dias, altaTemporada));
	}
	
	//Classes invalidas com valor limite
	@ParameterizedTest
	@CsvSource({
		"-1, true", //antes do limite zero
		"0, false"  //no limite zero
	})
	
	public void testeCalcularValorHospedagemClassesInvalidas(int dias, boolean altaTemporada) {
		ReservaHotel reserva = new ReservaHotel();
		
		assertThrows(
		        IllegalArgumentException.class,
		        () -> reserva.calcularValorHospedagem(dias, altaTemporada)
		    );
	}
}
