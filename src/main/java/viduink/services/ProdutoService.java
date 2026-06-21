package viduink.services;

import viduink.entities.Produto;
import viduink.utils.DateUtils;

import java.time.LocalDateTime;
import java.util.UUID;

//Classe responsável pelas regras de negócio do produto:
public class ProdutoService {

    //Método para processar os dados do produto:
    public void processarProduto(Produto produto) {

        //Gerando o ID do produto:
        produto.setId(UUID.randomUUID());

        //Calculando o valor total:
        produto.setTotal(
                produto.getPreco() * produto.getQuantidade()
        );

        //Gerando data e hora do cadastro:
        produto.setDataHoraCadastro(LocalDateTime.now());

        //Verificando se o produto está vencido:
        produto.setVencido(
                DateUtils.estaVencido(
                        produto.getDataValidade()
                )
        );

        //Verificando se o produto está próximo de vencer:
        produto.setExpirando(
                DateUtils.estaExpirando(
                        produto.getDataValidade(),
                        7
                )
        );
    }

    //Método para salvar o produto:
    public void salvarProduto(Produto produto) {

        //Criando objeto para salvar o arquivo:
        var arquivoService = new ArquivoService();

        //Executando a gravação:
        arquivoService.salvar(produto);
    }
}
