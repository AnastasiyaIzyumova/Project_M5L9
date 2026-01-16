package org.example.m5l9_metallica.service;

import org.example.m5l9_metallica.dao.entity.Person;
import org.example.m5l9_metallica.dao.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public Person createPerson(Person person) {
        return personRepository.save(person);
    }

    public Person getPerson(Long id) {
        return personRepository.findById(id).orElseThrow(() -> new RuntimeException("Person not found"));
    }

    public Person updatePerson(Long id, Person person) {
        if (!personRepository.existsById(id)) {
            throw new RuntimeException("Person not found");
        } else {
            return personRepository.save(person);
        }
    }

    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }
}
