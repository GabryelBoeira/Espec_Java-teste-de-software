package com.br.sistemarh.service;

import com.br.sistemarh.exception.IdadeInformadaException;

public class SistemaRhService {

    public String podeContratar(int idade) {
        if (idade < 0 || idade > 100) throw new IdadeInformadaException("Idade Informada invalida para poder contratar");

        if (idade <= 15 || idade >= 56) return "Não empregar";

        if (idade > 18) return "Tempo integral";

        return "Tempo parcial";
    }

}
