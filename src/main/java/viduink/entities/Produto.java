package viduink.entities;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

//Classe modelo de dados para Produto:
public class Produto {

    //Atributos do produto
    public UUID id;
    public String nome;
    public Double preco;
    public Integer quantidade;
    public Double total;
    public LocalDate dataValidade;
    public Boolean expirando;
    public Boolean vencido;
    public LocalDateTime dataHoraCadastro;

    //Metodo para salvar os dados do produto em um arquivo:
    public void salvarDados() {
        try {
            //Criar ou acessar o arquivo na máquina local: (pode ser especificado, como em: "c:\\Aula01\\produtos.txt").
            var fileWriter = new FileWriter("Produtos.txt", true);

            //Escrever as informações do produto no arquivo
            var printWriter = new PrintWriter(fileWriter);

            printWriter.write("\nID DO PRODUTO......: " + id);
            printWriter.write("\nNOME...............: " + nome);
            printWriter.write("\nPREÇO..............: " + preco);
            printWriter.write("\nQUANTIDADE.........: " + quantidade);
            printWriter.write("\nTOTAL..............: " + total);
            printWriter.write("\nDATA DE VALIDADE...: " + dataValidade);
            printWriter.write("\nPróximo de expirar: " + (expirando ? "SIM" : "NÃO"));
            printWriter.write("\nVENCIDO............: " + (vencido ? "SIM" : "NÃO"));

            //Espaçamento para melhor estética:
            printWriter.write("\n====================");
            //Fechando o arquivo:
            printWriter.close();

            //Mensagem de operação bem-sucedida:
            System.out.println("Produto cadastrado com sucesso!");

        } catch (Exception e) {
            //Mensagem de operação mal-sucedida:
            System.out.printf("\nFalha ao cadastrar produto.");
        }
    }
}
