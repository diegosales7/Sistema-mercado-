// Representa uma compra feita no mercado
public class Compra {
    private String descricao; // nome do produto
    private double valor;     // valor da compra

    // Construtor - cria a compra com nome e valor
    public Compra(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    // Getter e Setter da descrição
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Getter e Setter do valor
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    // Exibe a compra como texto
    @Override
    public String toString() {
        return descricao + " | R$ " + valor;
    }
}