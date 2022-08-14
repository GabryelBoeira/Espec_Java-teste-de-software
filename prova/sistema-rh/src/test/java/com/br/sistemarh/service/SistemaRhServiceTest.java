package com.br.sistemarh.service;

import com.br.sistemarh.exception.IdadeInformadaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SistemaRhServiceTest {

    private SistemaRhService sistemaRhService;

    @BeforeEach
    void beforeEach() {
        sistemaRhService = new SistemaRhService();
    }

    @Test
    @DisplayName(value = "Teste para valor invalido para contratar")
    void funcional1() {
        int idade = -10;

        assertThrows(IdadeInformadaException.class, () -> sistemaRhService.podeContratar(idade));
    }

    @Test
    @DisplayName(value = "Teste menor ou igual a 15 com retorno: Não empregar")
    void funcional2() {
        int idade = 15;

        String retorno =  sistemaRhService.podeContratar(idade);

        assertEquals("Não empregar", retorno);
    }

    @Test
    @DisplayName(value = "Teste para contrato de meio periodo, retorno: Tempo parcial")
    void funcional3() {
        int idade = 17;

        String retorno =  sistemaRhService.podeContratar(idade);

        assertEquals("Tempo parcial", retorno);
    }

    @Test
    @DisplayName(value = "Teste para contrato de periodo integral, retorno: Tempo integral")
    void funcional4() {
        int idade = 55;

        String retorno =  sistemaRhService.podeContratar(idade);

        assertEquals("Tempo integral", retorno);
    }

    @Test
    @DisplayName(value = "Teste maior que 55 com retorno: Não empregar")
    void funcional5() {
        int idade = 56;

        String retorno =  sistemaRhService.podeContratar(idade);

        assertEquals("Não empregar", retorno);
    }

}
