package br.com.junges.supermarket.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.junges.supermarket.dtos.PersonRequest;
import br.com.junges.supermarket.dtos.PersonResponse;
import br.com.junges.supermarket.services.PersonService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("persons")
public class PersonController {

	private final PersonService service;

	PersonController(PersonService service) {
		this.service = service;
	}

	@GetMapping
	public ResponseEntity<List<PersonResponse>> buscarTodos() {
		return ResponseEntity.ok(service.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<PersonResponse> findById(@PathVariable UUID id) {
		return ResponseEntity.ok(service.findById(id));
	}

	@PostMapping()
	public ResponseEntity<PersonResponse> create(@RequestBody @Valid PersonRequest request) {		
		return ResponseEntity.status(HttpStatus.CREATED)
        		.body(service.create(request));
	}

	@PutMapping("/{id}")
	public ResponseEntity<PersonResponse> update(@PathVariable UUID id, @RequestBody @Valid PersonRequest request) {		
		return ResponseEntity.ok(service.update(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable UUID id) {	
		service.delete(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}
}
