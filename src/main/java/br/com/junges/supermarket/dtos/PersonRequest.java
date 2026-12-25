package br.com.junges.supermarket.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

public record PersonRequest(
    @NotBlank String name, 
    @NotNull @Past LocalDate birthDate
) {}
