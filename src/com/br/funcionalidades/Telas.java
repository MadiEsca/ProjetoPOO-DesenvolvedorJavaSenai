package com.br.funcionalidades;

public class Telas {
// Classe criada para armazenar as "telas"
    public void telaInicial(){
        IO.println(
            """
               ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
               ┃   ★★   S I S T E M A   D E   C A D A S T R O   ★★        ┃
               ┃                < PRODUTOS & ESTOQUE >                    ┃
               ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
            
                          [ MENU PRINCIPAL - SELECIONE UMA AÇÃO ]
            
               ╔══════════════════════════════════════════════════════════╗
               ║  ▶  1. Cadastrar Novo Produto                            ║
               ║  ▶  2. Adicionar Estoque                                 ║
               ║  ▶  3. Remover Estoque                                   ║
               ║  ▶  4. Calcular Valor Total do Estoque                   ║
               ║  ▶  5. Mostrar informações do produto                    ║               
               ║  ▶  0. Sair do Programa                                  ║
               ╚══════════════════════════════════════════════════════════╝

            """
        );
    }

    public void telaCadastro(){
        IO.println(
        """
        ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
        ┃   ★★   S I S T E M A   D E   C A D A S T R O   ★★        ┃
        ┃                < PRODUTOS & ESTOQUE >                    ┃
        ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛

                        [ CADASTRAR NOVO PRODUTO ]

        ╔══════════════════════════════════════════════════════════╗
        ║  Nome do produto:  _____________________________________ ║
        ║                                                          ║
        ║  Código do produto: ____________________________________ ║
        ║                                                          ║
        ║  Preço unitário:  ______________________________________ ║
        ║                                                          ║
        ║  Quantidade inicial: ___________________________________ ║
        ║                                                          ║
        ║                ▶  [  CONFIRMAR CADASTRO  ]               ║
        ╚══════════════════════════════════════════════════════════╝
        """
        );
    }

    public void telaSair(){
        IO.println(
                """
                        ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
                        ┃   ★★   S I S T E M A   D E   C A D A S T R O   ★★        ┃
                        ┃                 < PRODUTOS & ESTOQUE >                   ┃
                        ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
                        
                                         [ ENCERRANDO O SISTEMA ]
                        
                                     Obrigado por utilizar nosso sistema!
                                         Todos os dados foram salvos.
                        
                        ╔══════════════════════════════════════════════════════════╗
                        ║  ▶  Programa finalizado com sucesso.                     ║
                        ║  ▶  Até a próxima, operador.                             ║
                        ╚══════════════════════════════════════════════════════════╝
                        
                """
        );
    }

    public void telaAdicionarEstoque() {
        System.out.println("""
                ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
                ┃      ★★   A D I C I O N A R   E S T O Q U E   ★★         ┃
                ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
                """);
    }

    public void telaRemoverEstoque() {
        System.out.println("""
                ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
                ┃      ★★   R E M O V E R   E S T O Q U E   ★★             ┃
                ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
                """);
    }

    public void telaValorTotal() {
        System.out.println("""
                ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
                ┃ ★★   V A L O R   T O T A L   D O   E S T O Q U E   ★★    ┃
                ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
                """);
    }

    public void produtoInvalido() {
        System.out.println("""
                ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
                ┃ ★★      P R O D U T O    I N E X I S T E N T E     ★★    ┃
                ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
                """);
    }
}