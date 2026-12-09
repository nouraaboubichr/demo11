package com.example.demo;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.ws.CompteSoapService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SoapServiceTest {

    @Autowired
    private CompteSoapService service;

    @Test
    void createGetDelete() {
        Compte c = service.createCompte(4000, TypeCompte.COURANT);
        assertNotNull(c.getId());
        assertNotNull(service.getCompteById(c.getId()));
        assertFalse(service.getComptes().isEmpty());
        assertTrue(service.deleteCompte(c.getId()));
        assertFalse(service.deleteCompte(c.getId()));
    }
}
