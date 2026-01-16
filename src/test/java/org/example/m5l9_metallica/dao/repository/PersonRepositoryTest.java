package org.example.m5l9_metallica.dao.repository;

import org.example.m5l9_metallica.dao.entity.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
class PersonRepositoryTest {

    @Autowired
    private PersonRepository personRepository;

    @Test
    void testSavePerson() {
        Person person = new Person(1L, 30, "192.168.1.1");
        personRepository.save(person);

        Person foundedPerson = personRepository.findById(1L).orElseThrow();
        assertEquals(30, foundedPerson.getAge());
        assertEquals("192.168.1.1", foundedPerson.getIpAddress());
    }
}