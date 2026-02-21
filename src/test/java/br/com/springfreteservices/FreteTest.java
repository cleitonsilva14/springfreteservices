package br.com.springfreteservices;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.springfreteservices.service.FreteService;

class FreteTest {


	private FreteService service = new FreteService();
	
	@BeforeEach
	void setUp() {
		
	}
	
	@Test
	void calcularValorFrete() {
		BigDecimal total = service.simulaFrete("terrestre", "GO", "DF", new BigDecimal("51"));
		
		assertEquals(new BigDecimal("25.5"), total);
		
	}
	
	@Test
	void calcularValorFrete2() {
		BigDecimal total = service.simulaFrete("terrestre", "GO", "DF", new BigDecimal("100"));
		
		assertEquals(new BigDecimal("50.0"), total);
		
	}
	

}
