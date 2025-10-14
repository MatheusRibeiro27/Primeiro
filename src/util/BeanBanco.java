
package util;
public class BeanBanco {

    private String nome;

    private int conta;

    private double valorNaConta;


    public BeanBanco(int conta , String nome ){

        this.conta = conta;
        this.nome = nome;

    }

    public BeanBanco (String nome , int conta, double deposittoInicial ){
        this.nome = nome;
        this.conta = conta;
        deposito(deposittoInicial);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setConta(int conta) {
        this.conta = conta;
    }

    public int getConta() {
        return conta;
    }

    public double getValorNaConta() {
        return valorNaConta;
    }



    public void deposito(double quantidade){

        valorNaConta += quantidade;


    }
  public void saque (double quantidade){

        valorNaConta -= quantidade + 5.0;



  }

  public String toString(){
        return "Conta "
                +conta
                + ", Nome "
                + nome
                + ", ValorNaConta: R$ "
                + String.format("%.2f", valorNaConta);
  }




}
