package br.com.springfreteservices.dto;

import java.math.BigDecimal;

public record FreteRequestDto(
		String categoria, 
		String origem, 
		String destino, 
		BigDecimal peso
	
	) {

}
