package model;

public class Funcionario {
    
    private Double salario;
    private TipoFuncao funcao;

    public Double getSalario() {
        return salario;
    }
    public void setSalario(Double salario) {
        this.salario = salario;
    }
    public TipoFuncao getFuncao() {
        return funcao;
    }
    public void setFuncao(TipoFuncao funcao) {
        this.funcao = funcao;
    }    
}
