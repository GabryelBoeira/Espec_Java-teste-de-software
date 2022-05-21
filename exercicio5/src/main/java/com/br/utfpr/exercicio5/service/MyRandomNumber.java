package com.br.utfpr.exercicio5.service;

import com.br.utfpr.exercicio5.exception.IntervaloInvalidoException;

import java.util.Random;

public class MyRandomNumber {

    public static Random random = new Random();
    private static final Integer[] ultimoRandom = {-1};

    /**
     * @param begin inicio do intervalo
     * @param end   fim do intervalo
     * @return retornar um numero aleatorio entre [begin, end]
     * o numero aleatorio retornado nao pode ser igual ao anterior
     * @throws IntervaloInvalidoException essa excecao eh lancada quando begin >= end ou (begin<0 || end<0)
     */
    public int nextRandomNumber(int begin, int end) throws IntervaloInvalidoException {

        int randomSelecionado = -1;

        if (begin < 0)
            throw new IntervaloInvalidoException("nao pode o valor ser menor que zero para 'begin'");
        if (end < 0)
            throw new IntervaloInvalidoException("nao pode o valor ser menor que zero para 'end'");
        if (begin >= end)
            throw new IntervaloInvalidoException("o valor inicial 'begin' precisa ser menor que 'end' para poder gerar o numero randômico");

        do {

            randomSelecionado = begin + random.nextInt((end - begin) + 1);

        } while (ultimoRandom[0] == randomSelecionado);

        ultimoRandom[0] = randomSelecionado;

        return randomSelecionado;
    }

}
