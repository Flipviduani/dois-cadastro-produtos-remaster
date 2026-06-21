package viduink;

import viduink.entities.Produto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    static void main() {
        //Sistema de cadastro de produtos:

        //Criando objeto para usar a Classe Scanner do Java:
        var scanner = new Scanner(System.in);

        //Criando objeto para formatar data, seguindo padrão escolhido:
        var formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        //Criando objeto (var = new) para acessar o conteúdo da classe Produto:
        var produto = new Produto();

        //Introdução FrontEnd do sistema para o usuário:
        System.out.print("Bem vindo ao sistema de cadastro de produtos!");
        System.out.println("\nPor favor, insira os dados abaixo:");

        //Pedindo o valor para o usuário:
        System.out.print("\nDigite o nome do produto: ");
        //Recebendo o valor e traduzindo para o sistema:
        produto.nome = scanner.nextLine();

        //Pedindo o valor para o usuário:
        System.out.print("\nDigite o preço (use a vírgula para centavos): ");
        //Recebendo o valor e traduzindo para o sistema:
        produto.preco = scanner.nextDouble();

        //Pedindo o valor para o usuário:
        System.out.print("\nDigite a quantidade: ");
        //Recebendo o valor e traduzindo para o sistema:
        produto.quantidade = scanner.nextInt();

        //Pedindo o valor para o usuário:
        System.out.print("\nDigite a validade: ");
        //Recebendo o valor e traduzindo para o sistema:
        produto.dataValidade = LocalDate.parse(scanner.next(), formatter);

        //Preenchendo os dados do produto que são de responsabilidade do sistema:
        produto.id = UUID.randomUUID(); //Gerando o ID do produto.
        produto.total = produto.preco * produto.quantidade; //Calculando o total.
        produto.dataHoraCadastro = LocalDateTime.now(); //Gerando a data e hora atuais.

        //Verificando se o produto está vencido:
        var dataAtual = LocalDate.now();
        var validade = produto.dataValidade;
        produto.vencido = validade.isBefore(dataAtual);

        //Verificando se está para vencer (nos próximos 7 dias):
        var limiteExpiracao = dataAtual.plusDays(7);

        produto.expirando =
                !produto.vencido &&
                        (validade.isEqual(dataAtual) || validade.isAfter(dataAtual)) &&
                        validade.isBefore(limiteExpiracao);

        //Salvando os dados do produto:
        produto.salvarDados();

        //Fim do sistema.
    }
}
