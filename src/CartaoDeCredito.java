import java.util.ArrayList;
import java.util.List;

// Representa um cartão de crédito com limite e saldo
public class CartaoDeCredito {
    private double limite;          // valor máximo do cartão
    private double saldo;           // quanto ainda pode gastar
    private List<Compra> compras;   // lista de compras feitas

    // Construtor - inicia o cartão com limite e saldo iguais
    public CartaoDeCredito(double limite) {
        this.limite = limite;
        this.saldo = limite;
        this.compras = new ArrayList<>();
    }

    // Getters e setters
    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Compra> getCompras() {
        return compras;
    }

    // Método para tentar adicionar uma compra
    public boolean adicionarCompra(Compra compra) {
        if (compra.getValor() <= saldo) {
            compras.add(compra);            // adiciona à lista
            saldo -= compra.getValor();     // subtrai do saldo
            return true; // compra aprovada
        } else {
            return false; // saldo insuficiente
        }
    }

    // Método para remover uma compra (caso o usuário queira)
    public boolean removerCompra(String descricao) {
        for (Compra compra : compras) {
            if (compra.getDescricao().equalsIgnoreCase(descricao)) {
                saldo += compra.getValor(); // devolve o valor ao saldo
                compras.remove(compra);
                return true;
            }
        }
        return false; // não encontrou a compra
    }
}
