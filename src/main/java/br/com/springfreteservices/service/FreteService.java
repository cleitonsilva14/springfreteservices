package br.com.springfreteservices.service;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.stereotype.Service;

import br.com.springfreteservices.service.strategy.FreteTerrestreStrategy;

@Service
public class FreteService {

	
	private final Map<String, FreteStrategy> strategies = Map.of(
			"terrestre", new FreteTerrestreStrategy()
	);
	
	
	public BigDecimal simulaFrete(String categoria, String origem, String destino, BigDecimal peso) {
		return strategies.get(categoria).simulaFrete(origem, destino, peso);
	}
}
