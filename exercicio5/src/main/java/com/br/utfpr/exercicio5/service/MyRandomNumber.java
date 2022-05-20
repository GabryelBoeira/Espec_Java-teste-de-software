package com.br.utfpr.exercicio5.service;

import com.br.utfpr.exercicio5.exception.IntervaloInvalidoException;

import java.util.Random;

public class MyRandomNumber {

    Random random = new Random();

    /**
     * @param begin inicio do intervalo
     * @param end   fim do intervalo
     *              o numero aleatorio retornado nao pode ser igual ao anterior
     * @return retornar um numero aleatorio entre [begin, end]
     * @throws IntervaloInvalidoException essa excecao eh lancada quando begin >= end ou (begin<0 || end<0)
     */
    public int nextRandomNumber(int begin, int end) throws IntervaloInvalidoException {


        if (begin < 0)

            throw new IntervaloInvalidoException("begin eh menor que zero");

        //TODO implementar o codigo aqui
        return -1;
    }
}
