package br.com.junges.supermarket.dtos;

import java.time.LocalDate;
import java.util.UUID;

public record PersonResponse(
    UUID id, 
    String name, 
    LocalDate birthDate
) {}
