package br.com.junges.supermarket.services;

import java.util.List;
import java.util.UUID;
import java.util.stream.StreamSupport;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.junges.supermarket.dtos.PersonRequest;
import br.com.junges.supermarket.dtos.PersonResponse;
import br.com.junges.supermarket.entities.Person;
import br.com.junges.supermarket.exceptions.RecordNotFoundException;
import br.com.junges.supermarket.mappers.PersonMapper;
import br.com.junges.supermarket.repositories.PersonRepository;

@Service
public class PersonService {

    /* Orientação do próprio java para usar no lugar de @Autowired */
    private final PersonRepository repository;

    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public PersonResponse create(PersonRequest request){
        return PersonMapper.toResponse(repository.save(PersonMapper.toEntity(request)));
    }

    @Transactional
    public PersonResponse update(UUID id, PersonRequest request){
        var person = findPerson(id);
        BeanUtils.copyProperties(request, person, "id");
        return PersonMapper.toResponse(repository.save(person));
    }

    @Transactional
    public void delete(UUID id){
        var person = findPerson(id);
        repository.delete(person);
    }

    @Transactional(readOnly = true)
    public List<PersonResponse> findAll() {
        return StreamSupport.stream(repository.findAll().spliterator(), false)
                                .map(PersonMapper::toResponse)
                                .toList();
    }

    @Transactional(readOnly = true)
    public PersonResponse findById(UUID id) {
        return PersonMapper.toResponse(findPerson(id));
    }

    public Person findPerson(UUID id) {
        return repository.findById(id).orElseThrow(() -> new RecordNotFoundException(String.format("Person not found %s", id)));
    }
}
