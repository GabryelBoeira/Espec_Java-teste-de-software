package service;

import model.Funcionario;

public class CalcularAjustesService {

    public Double calcularAjuste(Funcionario funcionario) {

        Double ajuste = 0d;
        switch(funcionario.getFuncao()) {
            case TESTADOR:

          
            break;
            case DESENVOLVEDOR:

            break;
            case GERENTE:

            break;

            case DBA:
            

            break;
        }

        return ajuste;
    }    
}
