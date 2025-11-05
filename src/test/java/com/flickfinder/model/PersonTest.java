package com.flickfinder.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PersonTest {

    private Person person;

    @BeforeEach
    public void setUp() {
        person = new Person(1, "John Doe", 1999);
    }

    @Test
    public void testPersonCreated() {
        assertEquals(1, person.getId());
        assertEquals("John Doe", person.getName());
        assertEquals(1999, person.getBirth());
    }

    @Test
    public void testPersonSetters() {
        person.setId(2);
        person.setName("Jane Doe");
        person.setBirth(2003);
        assertEquals(2, person.getId());
        assertEquals("Jane Doe", person.getName());
        assertEquals(2003, person.getBirth());
    }

}