import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Produto[] produtos = new Produto[3];

        for (int i = 0; i < produtos.length; i++) {
            System.out.println("Produto " + (i + 1));
            System.out.println("Digite o nome:");
            String nome = scanner.next();
            System.out.println("Digite a quantidade:");
            int quantidade = scanner.nextInt();

            while (quantidade < 0) {
                System.out.println("Quantidade inválida. Digite novamente a quantidade de " + nome + ":");
                quantidade = scanner.nextInt();
            }

            produtos[i] = new Produto(nome, quantidade);
        }

        long totalUnidades = 0;
        int totalReposicao = 0;

        System.out.println("\n--- Relatório de estoque ---");
        for (int i = 0; i < produtos.length; i++) {
            Produto produto = produtos[i];
            String situacao;

            if (produto.precisaReposicao()) {
                situacao = "Repor";
                totalReposicao++;
            } else {
                situacao = "Estoque OK";
            }

            totalUnidades += produto.getQuantidade();
            System.out.println(produto.getNome() + " - " + produto.getQuantidade() + " - " + situacao);
        }

        System.out.println("Total de unidades em estoque: " + totalUnidades);
        System.out.println("Produtos que precisam de reposição: " + totalReposicao);
        scanner.close();
    }
}