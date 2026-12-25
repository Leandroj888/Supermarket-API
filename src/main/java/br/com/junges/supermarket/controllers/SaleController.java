package br.com.junges.supermarket.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.junges.supermarket.dtos.SaleRequest;
import br.com.junges.supermarket.dtos.SaleResponse;
import br.com.junges.supermarket.services.SaleService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("sales")
public class SaleController {

	private final SaleService service;

	SaleController(SaleService service) {
		this.service = service;
	}

	@GetMapping
	public ResponseEntity<List<SaleResponse>> buscarTodos() {
		return ResponseEntity.ok(service.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<SaleResponse> findById(@PathVariable UUID id) {
		return ResponseEntity.ok(service.findById(id));
	}

	@PostMapping()
	public ResponseEntity<SaleResponse> create(@RequestBody @Valid SaleRequest request) {		
		return ResponseEntity.status(HttpStatus.CREATED)
        		.body(service.create(request));
	}
}
