package viduink.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

//Classe modelo de dados para Produto:
public class Produto {

    //Atributos do produto:
    private UUID id;
    private String nome;
    private Double preco;
    private Integer quantidade;
    private Double total;
    private LocalDate dataValidade;
    private Boolean expirando;
    private Boolean vencido;
    private LocalDateTime dataHoraCadastro;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }

    public Boolean getExpirando() {
        return expirando;
    }

    public void setExpirando(Boolean expirando) {
        this.expirando = expirando;
    }

    public Boolean getVencido() {
        return vencido;
    }

    public void setVencido(Boolean vencido) {
        this.vencido = vencido;
    }

    public LocalDateTime getDataHoraCadastro() {
        return dataHoraCadastro;
    }

    public void setDataHoraCadastro(LocalDateTime dataHoraCadastro) {
        this.dataHoraCadastro = dataHoraCadastro;
    }
}
