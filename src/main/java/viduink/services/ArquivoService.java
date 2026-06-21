package viduink.services;

import viduink.entities.Produto;

import java.io.FileWriter;
import java.io.PrintWriter;

//Classe responsável pela gravação dos dados:
public class ArquivoService {

    //Método para salvar os dados do produto:
    public void salvar(Produto produto) {

        try {

            //Criar ou acessar o arquivo na máquina local:
            var fileWriter = new FileWriter("Produtos.txt", true);

            //Escrever as informações do produto no arquivo:
            var printWriter = new PrintWriter(fileWriter);

            printWriter.write("\nID DO PRODUTO......: " + produto.getId());
            printWriter.write("\nNOME...............: " + produto.getNome());
            printWriter.write("\nPREÇO..............: " + produto.getPreco());
            printWriter.write("\nQUANTIDADE.........: " + produto.getQuantidade());
            printWriter.write("\nTOTAL..............: " + produto.getTotal());
            printWriter.write("\nDATA DE VALIDADE...: " + produto.getDataValidade());
            printWriter.write("\nPróximo de expirar: "
                    + (produto.getExpirando() ? "SIM" : "NÃO"));
            printWriter.write("\nVENCIDO............: "
                    + (produto.getVencido() ? "SIM" : "NÃO"));

            //Espaçamento para melhor estética:
            printWriter.write("\n====================");

            //Fechando o arquivo:
            printWriter.close();

            //Mensagem de operação bem-sucedida:
            System.out.println("Produto cadastrado com sucesso!");

        } catch (Exception e) {

            //Mensagem de operação mal-sucedida:
            System.out.println("Falha ao cadastrar produto.");
        }
    }
}
