package appBanco;

public class Main {

    public static void main(String[] args) {
        Conta CC = new ContaCorrente(19284, 38472, "felipe", 100);
        Conta CP = new ContaPoupança(27843, 13743, "eric", 100);
        Conta PJ = new ContaPessoaJuridica(57483, 93853, "andre", 100);

        System.out.println("----Contas Saques, Depositos e Saldo----\n");

        System.out.println("Conta Corrente:");
        CC.calcularTarifaMensal();
        CC.exibirSaldo();
        CC.sacar(10);
        CC.exibirSaldo();
        System.out.println();
        System.out.println("Conta Poupança:");
        CP.calcularTarifaMensal();
        CP.exibirSaldo();
        CP.sacar(10);
        CP.exibirSaldo();
        System.out.println();
        System.out.println("Conta Pessoa Juraidica:");
        PJ.calcularTarifaMensal();
        PJ.exibirSaldo();
        PJ.sacar(10);
        PJ.exibirSaldo();


    }



}