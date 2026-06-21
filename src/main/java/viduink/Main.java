package viduink;

import viduink.entities.Produto;
import viduink.services.ProdutoService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Sistema de cadastro de produtos:

        //Criando objeto para usar a Classe Scanner do Java:
        var scanner = new Scanner(System.in);

        //Criando objeto para formatar data, seguindo padrão escolhido:
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        //Criando objeto para acessar os serviços de produto:
        var produtoService = new ProdutoService();

        //Criando objeto para armazenar os dados do produto:
        var produto = new Produto();

        //Introdução FrontEnd do sistema para o usuário:
        System.out.print("Bem vindo ao sistema de cadastro de produtos!");
        System.out.println("\nPor favor, insira os dados abaixo:");

        //Pedindo o valor para o usuário:
        System.out.print("\nDigite o nome do produto: ");

        //Recebendo o valor e traduzindo para o sistema:
        produto.setNome(scanner.nextLine());

        //Pedindo o valor para o usuário:
        System.out.print("\nDigite o preço (use vírgula para centavos): ");

        //Recebendo o valor e traduzindo para o sistema:
        produto.setPreco(scanner.nextDouble());

        //Pedindo o valor para o usuário:
        System.out.print("\nDigite a quantidade: ");

        //Recebendo o valor e traduzindo para o sistema:
        produto.setQuantidade(scanner.nextInt());

        //Pedindo o valor para o usuário:
        System.out.print("\nDigite a validade: ");

        //Recebendo o valor e traduzindo para o sistema:
        produto.setDataValidade(
                LocalDate.parse(scanner.next(), formatter)
        );

        //Processando as informações do produto:
        produtoService.processarProduto(produto);

        //Salvando os dados do produto:
        produtoService.salvarProduto(produto);

        //Fechando o scanner:
        scanner.close();

        //Fim do sistema.
    }
}