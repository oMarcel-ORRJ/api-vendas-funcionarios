package org.example.apivendah2.model;

import jakarta.persistence.*;

@Entity
public class Venda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;
    private String dataVenda;
    private String nomeProduto;
    private Double valorProduto;
    private Integer qtd;
    private Double valorTotalVenda;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "funcionario_id")
    private Funcionario funcionario;

    @Transient
    private Long funcionarioId;

    public Venda() {}

    public Long getId() { return id; }
    public String getDescricao() { return descricao; }
    public String getDataVenda() { return dataVenda; }
    public String getNomeProduto() { return nomeProduto; }
    public Double getValorProduto() { return valorProduto; }
    public Integer getQtd() { return qtd; }
    public Double getValorTotalVenda() { return valorTotalVenda; }
    public Funcionario getFuncionario() { return funcionario; }
    public Long getFuncionarioId() { return funcionarioId; }

    public void setId(Long id) { this.id = id; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setDataVenda(String dataVenda) { this.dataVenda = dataVenda; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }
    public void setValorProduto(Double valorProduto) { this.valorProduto = valorProduto; }
    public void setQtd(Integer qtd) { this.qtd = qtd; }
    public void setValorTotalVenda(Double valorTotalVenda) { this.valorTotalVenda = valorTotalVenda; }
    public void setFuncionario(Funcionario funcionario) { this.funcionario = funcionario; }
    public void setFuncionarioId(Long funcionarioId) { this.funcionarioId = funcionarioId; }
}
