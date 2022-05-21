package com.br.utfpr.exercicio5.service;

import com.br.utfpr.exercicio5.exception.IntervaloInvalidoException;
import org.junit.Before;
import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class MyRandomNumberTest {

    @Before
    public void clean() {

        Random number = new Random();
        MyRandomNumber.random = number;
    }

    @Test
    public void gerarRadomNumberComSucesso() {

        MyRandomNumber myRandomNumber = new MyRandomNumber();

        Random number = mock(Random.class);
        when(number.nextInt(11)).thenReturn(9);
        MyRandomNumber.random = number;

        int resultado1 = myRandomNumber.nextRandomNumber(0, 10);

        assertEquals(9, resultado1);
    }

    @Test
    public void validarNaoRepeticaoDoUltimoValorRetornado() {

        MyRandomNumber myRandomNumber = new MyRandomNumber();

        int resultado1 = myRandomNumber.nextRandomNumber(1, 2);
        int resultado2 = myRandomNumber.nextRandomNumber(1, 2);

        assertNotEquals("Erro: o resultado atual e igual ao resultado anterior: ", resultado1, resultado2);
    }

    @Test
    public void beginMenorQueZeroException() {

        MyRandomNumber myRandomNumber = new MyRandomNumber();

        Throwable validarMensagem = assertThrows(IntervaloInvalidoException.class, () -> {
            myRandomNumber.nextRandomNumber(-1, 10);
        });

        assertEquals("nao pode o valor ser menor que zero para 'begin'", validarMensagem.getMessage());
    }

    @Test
    public void endMenorQueZeroException() {

        MyRandomNumber myRandomNumber = new MyRandomNumber();

        Throwable validarMensagem = assertThrows(IntervaloInvalidoException.class, () -> {
            myRandomNumber.nextRandomNumber(10, -1);
        });

        assertEquals("nao pode o valor ser menor que zero para 'end'", validarMensagem.getMessage());
    }

    @Test
    public void beginMaiorQueEndException() {

        MyRandomNumber myRandomNumber = new MyRandomNumber();

        Throwable validarMensagem = assertThrows(IntervaloInvalidoException.class, () -> {
            myRandomNumber.nextRandomNumber(10, 6);
        });

        assertEquals("o valor inicial 'begin' precisa ser menor que 'end' para poder gerar o numero randômico", validarMensagem.getMessage());
    }

    @Test
    public void beginIgualQueEndException() {

        MyRandomNumber myRandomNumber = new MyRandomNumber();

        Throwable validarMensagem = assertThrows(IntervaloInvalidoException.class, () -> {
            myRandomNumber.nextRandomNumber(5, 5);
        });

        assertEquals("o valor inicial 'begin' precisa ser menor que 'end' para poder gerar o numero randômico", validarMensagem.getMessage());
    }

}
