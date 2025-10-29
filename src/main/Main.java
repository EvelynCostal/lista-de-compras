package main;

import modelos.Carrinho;
import modelos.CartaoCredito;


import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int controle = 1;

        Scanner scan = new Scanner(System.in);


        System.out.println("Digite o limite do cartão");
        CartaoCredito cartao = new CartaoCredito(scan.nextInt());


        do {
        System.out.println("Digite o nome do produto que você deseja comprar");
        Carrinho carrinho = new Carrinho(scan.next());

        System.out.println("Digite o valor do produto que você deseja comprar");
        carrinho.setValor(scan.nextFloat());

        if(cartao.permissaoCompra(carrinho)){

            System.out.println("Compra realizada! O seu saldo é " + cartao.getSaldo());
            System.out.println(carrinho);
            System.out.println("Gostaria de continuar comprando?" +
                    "1 - SIM" +
                    "0 - NÃO");
            controle = scan.nextInt();
            while (controle != 0 & controle != 1) {
                System.out.println("opção inválida, digite novamente");
                controle = scan.nextInt();
            }

        } else if (!cartao.permissaoCompra(carrinho)){
            controle =0;
            System.out.println("Sem saldo suficiente ");

        }




        }while (controle == 1);
    }
}