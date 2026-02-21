package br.com.springfreteservices.service.strategy;

import java.math.BigDecimal;

import br.com.springfreteservices.service.FreteStrategy;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FreteTerrestreStrategy implements FreteStrategy {

	
	private final BigDecimal TAXA = new BigDecimal(0.5);
	
	
	@Override
	public BigDecimal simulaFrete(String origem, String destino, BigDecimal peso) {
		
		BigDecimal total = peso.multiply(TAXA);
		
		log.info("Resultado: {} -> {} = {}",origem, destino,  total);
		
		return total;
	}

}
