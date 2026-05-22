package Questao08;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class SistemaDeDeliveryTeste {
	
	//Classes Válidas
	
	@ParameterizedTest(name = "{index} => distancia={0}, taxa={1}")
    @CsvSource({
        // até 5 km → taxa fixa
        "3, 5.00",
        // entre 5 e 12 km → taxa progressiva
        "8, 9.50",
        // acima de 12 km → taxa fixa
        "15, 18.00",

        // Valor limite
        "0.1, 5.00",  //acima do limite de 0
        "4.9, 5.00",  //abaixo do limite 5km
        "5.0, 5.00",  //no limite 5km
        "5.1, 5.15", //acima do limite 5km
        "11.9, 15.35", //abaixo do limite de 12 km
        "12.0, 15.50", //no limite de 12 km
        "12.1, 18.00" //acima do limite de 12 km
    })
    void testeCalcularTaxaEntregaValidos( double distanciaKm, double taxaEsperada) {

		SistemaDeDelivery delivery = new SistemaDeDelivery();

        assertEquals( taxaEsperada, delivery.calcularTaxaEntrega(distanciaKm), 0.01);
    }

    
    // Classes inválidas com valor limite

    @ParameterizedTest
    @ValueSource(doubles = {
        -0.1, //antes do limite zero
        0 //no limite zero
    })
    void testeCalcularTaxaEntregaInvalidos(double distanciaKm) {

        SistemaDeDelivery delivery = new SistemaDeDelivery();

        assertThrows(
                IllegalArgumentException.class,
                () -> delivery.calcularTaxaEntrega(distanciaKm)
        );
    }
}
