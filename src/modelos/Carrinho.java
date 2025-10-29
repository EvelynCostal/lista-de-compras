package modelos;

public class Carrinho {
    private String nome;
    private float valor;

    public Carrinho(String nome) {
        this.nome = nome;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public float getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Carrinho: " +
                "nome= " + nome +
                " valor= " + valor;
    }
}
