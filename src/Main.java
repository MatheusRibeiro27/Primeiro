import util.BeanBanco;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);


        System.out.print("Informe o seu Nome: ");
        String nome = sc.nextLine();
        System.out.print("Informe o numero da conta: ");
        int conta = sc.nextInt();

        System.out.print("Você deseja fazer um deposito inicial? (s/n); ");
        char response = sc.next().charAt(0);

        BeanBanco banco;
        if (response == 's' ) {
            System.out.print("De quanto é o deposito inicial?: ");
            double depositInicial = sc.nextDouble();
             banco = new BeanBanco(nome, conta, depositInicial);


        }

        else {
            banco = new BeanBanco(conta, nome);
        }
        System.out.println();
        System.out.print("Informações da conta: ");
        System.out.println(banco);

        System.out.print("Precisamos fazer um déposito: ");
        double depositoValor = sc.nextDouble();
        banco.deposito(depositoValor);
        System.out.println(banco);


        System.out.println();
        System.out.print("De quanto é o seu saque: ");
        double saque1 = sc.nextDouble();
        banco.saque(saque1);
        System.out.print("Atualização da conta: ");
        System.out.println(banco);















     sc.close();
    }
}