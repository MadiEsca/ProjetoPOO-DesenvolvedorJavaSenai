package com.br.funcionalidades;
import java.util.Scanner;
import com.br.funcionalidades.Cadastro;
import org.jetbrains.annotations.NotNull;

public class Estoque{
    //  ========= IMPORTAÇÂO DE SISTEMAS =========
    Telas telas = new Telas();

    //  Variáveis
    int quantidade;

    // Scanner
    Scanner input = new Scanner(System.in);

    public void adicionar(@NotNull Cadastro SistemaCadastro) {
//      Loading da tela
        telas.telaAdicionarEstoque();
//      Variável que guarda nosso produto cadastrado
        var produto = SistemaCadastro.p;
//      Validando se o objeto produto já foi criado
        // A validação se dá por meio da verificação da existencia do código do produto
        if(produto.getNome() != null){
            IO.print("INSIRA A QUANTIDADE A SER ACRESCIDA: █ ");
            this.quantidade = input.nextInt();
            produto.adicionarEstoque(this.quantidade);
        } else{
            telas.produtoInvalido();
        }
    }

    public void reduzir(@NotNull Cadastro SistemaCadastro){
//      Loading da tela
        telas.telaRemoverEstoque();

//      Variável que guarda nosso produto cadastrado
        var produto = SistemaCadastro.p;

//      Validando se o objeto produto já foi criado
        // A validação se dá por meio da verificação da existencia do código do produto
        if(produto.getNome() != null){
            IO.print("INSIRA A QUANTIDADE A SER DECREMENTADA: █ ");
            this.quantidade = input.nextInt();
            produto.removerEstoque(this.quantidade);
        } else {
            telas.produtoInvalido();
        }
    }

    public void mostrarInformacoes(@NotNull Cadastro SistemaCadastro){
        var produto = SistemaCadastro.p;

        produto.showAllInfo();
    }

    public void calcularEstoqueTotal(@NotNull Cadastro SistemaCadastro){
        var produto = SistemaCadastro.p;
        if(produto.getNome() != null){
            double valorEstoqueTotal = produto.getPrecoUnitario() * produto.getQuantidade();
            IO.println(String.format("O valor total do estoque é de: R$: %.2f", valorEstoqueTotal));
        } else {
            telas.produtoInvalido();
        }
    }
}