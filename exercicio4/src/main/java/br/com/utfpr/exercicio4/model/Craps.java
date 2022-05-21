package br.com.utfpr.exercicio4.model;

public class Craps {
    private int soma;
    private int ponto;
    private int vencedor;
    private boolean primeiraRodada = true;
    private Dado dado;

    void setDado(Dado novoDado) {
        this.dado = novoDado;
    }

    public boolean isFimDeJogo() {
        return vencedor == 1 || vencedor == 2;
    }

    public int getVencedor() {
        return vencedor;
    }

    public int rolarDados() {

        soma = dado.rolar() + dado.rolar();
        if (primeiraRodada) {
            if (soma == 7 || soma == 11)
                vencedor = 1;
            else if (soma == 2 || soma == 3 || soma == 12)
                vencedor = 2;
            else
                ponto = soma;
            primeiraRodada = false;

        } else {
            if (soma == ponto)
                vencedor = 1;
            else if (soma == 7)
                vencedor = 2;
        }

        return soma;
    }
}

