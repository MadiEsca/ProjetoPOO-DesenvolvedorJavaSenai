import com.br.classes.Produto;
import com.br.funcionalidades.Telas;
import com.br.funcionalidades.Cadastro;
import com.br.funcionalidades.Estoque;

void main(String[] args) throws IOException {
    String opcaoUsuario;

    //  Scanner que armazenará as informações digitadas pelo usuário
    Scanner input = new Scanner(System.in);

    //  ========= IMPORTAÇÂO DE SISTEMAS =========
    //  Importando o sistema de cadastro
    Cadastro sistemaCadastro = new Cadastro();
    //  Importando o sistema de telas
    Telas telas = new Telas();
    //  Importando o sistema de estoque
    Estoque sistemaEstoque = new Estoque();

    do {
        // Chamada para a tela inicial
        telas.telaInicial();
        IO.print("ENTER COMMAND: █ ");
        opcaoUsuario = input.next();

        switch (opcaoUsuario){
            case "1" -> sistemaCadastro.iniciar(input);
            case "2" -> sistemaEstoque.adicionar(sistemaCadastro);
            case "3" -> sistemaEstoque.reduzir(sistemaCadastro);
            case "4" -> sistemaEstoque.calcularEstoqueTotal(sistemaCadastro);
            case "5" -> sistemaEstoque.mostrarInformacoes(sistemaCadastro);
            case "0" -> {
                telas.telaSair();
                input.close();
            }
        }

    }while (!opcaoUsuario.equals("0"));
}