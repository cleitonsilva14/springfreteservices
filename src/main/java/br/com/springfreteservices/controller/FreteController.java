package br.com.springfreteservices.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.springfreteservices.dto.FreteRequestDto;
import br.com.springfreteservices.service.FreteService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/frete")
@RequiredArgsConstructor
public class FreteController {
	
	private final FreteService freteService;
	
	@PostMapping("/simulacao")
	public ResponseEntity<?> simulaFrete(@RequestBody FreteRequestDto requestDto){
		
		return ResponseEntity
				.ok()
				.body(freteService.simulaFrete(requestDto.categoria(), requestDto.origem(), requestDto.destino(), requestDto.peso()));
		
	}
}
