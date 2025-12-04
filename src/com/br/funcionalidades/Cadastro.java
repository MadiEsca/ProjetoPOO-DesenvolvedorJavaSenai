package com.br.funcionalidades;
import com.br.classes.Produto;

import java.util.InputMismatchException;
import java.util.Scanner;

//  Classe criada para realizar o cadastro de produtos dentro do "sistema"
public class Cadastro {
//  Importação da primeira tela
    Telas telas = new Telas();

//    Scanner input = new Scanner(System.in);
    private String nome;
    private String code;
    private double precoUnit;
    private int quantidade;
    final Produto p = new Produto();

    public void iniciar(Scanner input){
        telas.telaCadastro();

        IO.print("INSIRA O NOME DO PRODUTO: █ ");
        this.nome = input.next();
        IO.print("INSIRA O CÓDIGO DO PRODUTO: █ ");
        this.code = input.next();
        IO.print("INSIRA O PREÇO DO PRODUTO: █ ");
        this.precoUnit = input.nextDouble();
        IO.print("INSIRA A QUANTIDADE DE PRODUTOS: █ ");
        this.quantidade = input.nextInt();

        p.setNome(nome);
        p.setCodigo(code);
        p.setQuantidade(quantidade);
        p.setPrecoUnitario(precoUnit);
        p.showAllInfo();
    }
}