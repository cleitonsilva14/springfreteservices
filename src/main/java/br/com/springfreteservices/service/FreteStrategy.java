package br.com.springfreteservices.service;

import java.math.BigDecimal;

public interface FreteStrategy {

	BigDecimal simulaFrete(String origem, String destino, BigDecimal peso);
	
}
