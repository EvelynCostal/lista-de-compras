package modelos;

import java.util.ArrayList;
import java.util.List;

public class CartaoCredito {

    private float limite;
    private float saldo;
    private List<Carrinho> listaDeProdutos;

    public CartaoCredito(int limite) {
        this.limite = (float) limite;
        this.saldo = (float) limite;
        this.listaDeProdutos = new ArrayList();
    }

    public float getSaldo() {
        return this.saldo;
    }

    public float getLimite() {
        return this.limite;
    }

    public List<Carrinho> getListaDeProdutos() {
        return listaDeProdutos;
    }

    public boolean permissaoCompra(Carrinho carrinho) {
        if (carrinho.getValor() <= this.saldo) {
            this.saldo -= carrinho.getValor();
            this.listaDeProdutos.add(carrinho);
            return true;
        }

        return false;
    }
}

