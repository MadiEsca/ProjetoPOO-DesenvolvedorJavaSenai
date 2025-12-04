package com.br.classes;

import java.util.Scanner;

public class Produto {
    private String nome;
    private String codigo;
    private double precoUnitario;
    private int quantidade;

    // Contrutores

    // Padrão
    public Produto(){}

    // Todos os argumentos
    public Produto(String Nome, String Codigo, double PrecoUnitario, int Quantidade ){
        this.nome = Nome;
        this.codigo = Codigo;
        this.quantidade = Quantidade;
        this.precoUnitario = PrecoUnitario;
    }

    // Métodos
    public void adicionarEstoque(int Quantidade){
        if (Quantidade>0) {
            this.quantidade += Quantidade;
            IO.println(String.format("Quantidade acrescida ao produto %s em %d unidades :) Quantia atual: %d", this.nome, Quantidade, this.quantidade));
        } else{
            IO.println(String.format("Valor inválido :( A quantidade do produto %s não foi alterada: %d", this.nome,  this.quantidade));
        }
    }

    public void removerEstoque(int Quantidade){
        if (Quantidade > 0 && this.quantidade >= Quantidade) {
            this.quantidade -= Quantidade;
            IO.println(String.format("Quantidade reduzida do produto %s em %d unidades :) Quantia atual: %d", this.nome, Quantidade, this.quantidade));
        } else{
            IO.println(String.format("Valor muito alto :( A quantidade do produto %s não foi alterada: %d", this.nome, this.quantidade));
        }
    }

    public void showAllInfo(){
        IO.println(String.format(
                """
                Nome Produto: %s
                Código do Produto: %s
                Preço Unitário: R$: %.2f
                Quantidade Inicial: %d
                """, this.nome, this.codigo, this.precoUnitario, this.quantidade
        ));
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
}