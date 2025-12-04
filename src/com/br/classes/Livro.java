package com.br.classes;

public class Livro {
    // Atributos
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private int quantidadePaginas;

    //Construtor Vazio
    public Livro(){}
    //Contrutor completo
    public Livro(String Titulo, String Autor, int AnoPublicacao, int QuantidadePaginas){
        this.titulo = Titulo;
        this.anoPublicacao = AnoPublicacao;
        this.autor = Autor;
        this.quantidadePaginas = QuantidadePaginas;
    }

    // Métodos
    public double calcularTempoLeitura(){
        double tempoPorPaginaMin = 0.3;
        double tempoLeitura = this.quantidadePaginas * tempoPorPaginaMin;
        return tempoLeitura;
    }

    public void exibirInformacoes(){
        IO.println(String.format(
                """
                As informações do livro são:
                Titulo: %s
                Autor: %s
                Ano de publicação: %d
                Quantidade de páginas: %d
                Tempo de Leitura Médio: %f.1
                """, this.titulo, this.autor, this.anoPublicacao, this.quantidadePaginas, this.calcularTempoLeitura()
        ));
    }

    //getters e setters
    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setQuantidadePaginas(int quantidadePaginas) {
        this.quantidadePaginas = quantidadePaginas;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getQuantidadePaginas() {
        return quantidadePaginas;
    }

    public String getAutor() {
        return autor;
    }
}
