package org.example.m5l9_metallica.service;

import org.example.m5l9_metallica.dao.entity.Person;
import org.example.m5l9_metallica.dao.repository.PersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class PersonServiceTest {

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private PersonService personService;

    private Person person;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        person = new Person(1L, 30, "192.168.1.1");
    }

    @Test
    void createPerson() {
        when(personRepository.save(any(Person.class))).thenReturn(person);

        Person createdPerson = personService.createPerson(person);

        assertNotNull(createdPerson);
        assertEquals(30, createdPerson.getAge());
        assertEquals("192.168.1.1", createdPerson.getIpAddress());
    }

    @Test
    void getPerson() {
    }

    @Test
    void updatePerson() {
    }

    @Test
    void deletePerson() {
    }
}