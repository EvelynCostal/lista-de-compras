package modelos;

public class Carrinho implements Comparable<Carrinho>{
    private String nome;
    private double valor;

    public Carrinho(String nome) {
        this.nome = nome;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "nome = " + nome +
                ", valor = " + valor;
    }

    @Override
    public int compareTo(Carrinho o) {
        return Double.valueOf(this.valor).compareTo(Double.valueOf(o.valor)) ;
    }
}
