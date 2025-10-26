import java.util.Scanner;

// Classe principal — controla o menu do sistema
public class Principal {

    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        // Solicita o limite inicial do cartão
        System.out.print("Digite o limite do seu cartão: ");
        double limite = leitura.nextDouble();
        leitura.nextLine(); // limpa o buffer

        // Cria um novo cartão com o limite informado
        CartaoDeCredito cartao = new CartaoDeCredito(limite);

        boolean continuar = true;

        while (continuar) {

            // Menu de opções
            String menu = """
                    \n------------ MENU DO MERCADO ---------------
                    1 - Adicionar compra
                    2 - Mostrar compras
                    3 - Remover compra
                    0 - Sair
                    Escolha: """;

            System.out.print(menu);
            int opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {

                // Adicionar compra
                case 1:
                    System.out.print("Digite a descrição da compra: ");
                    String descricao = leitura.nextLine();

                    System.out.print("Digite o valor da compra: ");
                    double valor = leitura.nextDouble();
                    leitura.nextLine();

                    // Cria o objeto Compra
                    Compra novaCompra = new Compra(descricao, valor);

                    // Tenta registrar a compra no cartão
                    if (cartao.adicionarCompra(novaCompra)) {
                        System.out.println("✅ Compra aprovada!");
                        System.out.println("Limite restante: R$ " + cartao.getSaldo());
                    } else {
                        System.out.println("❌ Limite insuficiente para essa compra!");
                    }
                    break;

                // Mostrar todas as compras
                case 2:
                    System.out.println("\n🧾 Compras realizadas:");
                    for (Compra c : cartao.getCompras()) {
                        System.out.println(c);
                    }
                    System.out.println("Saldo restante: R$ " + cartao.getSaldo());
                    break;

                // Remover uma compra específica
                case 3:
                    System.out.print("Digite o nome da compra a remover: ");
                    String remover = leitura.nextLine();

                    if (cartao.removerCompra(remover)) {
                        System.out.println(remover + " removido com sucesso!");
                        System.out.println("Novo saldo: R$ " + cartao.getSaldo());
                    } else {
                        System.out.println("Compra não encontrada!");
                    }
                    break;

                // Sair
                case 0:
                    continuar = false;
                    break;

                // Caso inválido
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        System.out.println("Programa encerrado. Obrigado!");
        leitura.close();
    }
}