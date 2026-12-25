package br.com.junges.supermarket.mappers;

import br.com.junges.supermarket.dtos.PersonRequest;
import br.com.junges.supermarket.dtos.PersonResponse;
import br.com.junges.supermarket.entities.Person;

public class PersonMapper{
    private PersonMapper(){
    }

    public static Person toEntity(PersonRequest request) {
        return new Person(request.name(), request.birthDate());
    }

    public static PersonResponse toResponse(Person person) {
        return new PersonResponse(
            person.getId(),
            person.getName(),
            person.getBirthDate()
        );
    }
}
