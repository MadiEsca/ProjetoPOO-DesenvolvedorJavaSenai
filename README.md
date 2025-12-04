---
# 🗃️ **Sistema de Controle de Estoque — Terminal Java**

> Projeto acadêmico para gerenciamento de produtos e controle de estoque via terminal.

---

## 📌 **Sumário**

* [Visão Geral](#visão-geral)
* [Estrutura Geral do Sistema](#estrutura-geral-do-sistema)
* [Arquitetura e Funções dos Módulos](#arquitetura-e-funções-dos-módulos)

    * [Main](#main)
    * [Cadastro](#cadastro)
    * [Estoque](#estoque)
    * [Produto](#produto)
    * [com.br.funcionalidades.Telas e IO](#telas-e-io)
* [Fluxo de Execução](#fluxo-de-execução)
* [O que já está pronto](#o-que-já-está-pronto)
* [O que falta implementar (pendências)](#o-que-falta-implementar-pendências)
* [Próximos passos recomendados](#próximos-passos-recomendados)

---

# 📚 **Visão Geral**

O projeto consiste em um sistema simples de **controle de estoque** executado inteiramente no terminal.

Ele permite:

* Cadastro de um produto
* Adição de estoque
* Remoção de estoque
* (a implementar) Cálculo do valor total do estoque
* Interação via menu do-while

Toda a lógica é distribuída em módulos dedicados, seguindo um estilo aproximado de **MVC simplificado**.

---

# 🧱 **Estrutura Geral do Sistema**

```
src/
 ├─ Main.java
 ├─ com.br.funcionalidades.Telas.java         (não enviado, mas utilizado)
 ├─ IO.java            (não enviado, mas utilizado)
 └─ com/
     └─ br/
         └─ classes/
             └─ Produto.java
```

---

# 🧩 **Arquitetura e Funções dos Módulos**

A seguir, uma explicação **objetiva** e **funcional** sobre o papel de cada parte do sistema e a lógica por trás.

---

## 🟦 **Main**

**Função:** Orquestrador do sistema.

Responsabilidades:

* Instanciar módulos (Cadastro, Estoque, com.br.funcionalidades.Telas)
* Exibir o menu inicial
* Ler comandos do usuário
* Encaminhar ações para os módulos corretos
* Controlar o loop do programa

> O Main não realiza nenhuma regra de negócio. Ele apenas chama quem deve trabalhar.

---

## 🟩 **Cadastro**

**Função:** Criar e configurar o objeto Produto.

Responsabilidades:

* Exibir a tela de cadastro
* Capturar nome, código, quantidade e preço
* Preencher um objeto `Produto` através dos setters
* Exibir as informações cadastradas

> Atua como um “controller” responsável por montar o produto.

---

## 🟧 **Estoque**

**Função:** Manipular quantidades do produto.

Responsabilidades:

* Exibir telas específicas (adicionar/remover)
* Validar se o produto já foi cadastrado
* Executar regras de alteração de estoque

    * adicionarEstoque
    * removerEstoque (implementação ainda incorreta)

> Esse módulo recebe o objeto vindo de Cadastro e o manipula direto.

---

## 🟥 **Produto** (Model)

**Função:** Representa um produto real.

Atributos:

* nome
* código
* quantidade
* preçoUnitario

Regras de negócio:

* adicionarEstoque
* removerEstoque
* showAllInfo

> É o único arquivo que deve guardar estado e conter regras de negócio reais.

---

## 🟪 **com.br.funcionalidades.Telas e IO**

Não enviados, mas inferidos pelo uso.

* **com.br.funcionalidades.Telas** → responsável por mostrar interfaces estilizadas
* **IO** → abstração para `print` e `println`

> Ambos seguem boas práticas ao retirar lógica visual do Main.

---

# 🔁 **Fluxo de Execução**

1. Programa inicia em `Main`
2. Menu principal é exibido
3. Usuário escolhe uma opção
4. Main chama o módulo adequado

    * 1 → Cadastro
    * 2 → Estoque (adicionar)
    * 3 → Estoque (remover)
    * 4 → Calcular valor total (ainda não implementado)
5. Produto é manipulado
6. com.br.funcionalidades.Telas exibem resultados

---

# ✅ **O que já está pronto**

### ✔ Funcionalidades concluídas

* Cadastro completo do produto
* Exibição das informações do produto
* Adição de estoque funcionando
* Remoção de estoque estruturada
* Classe Produto 100% implementada
* Menu do-while funcional
* Separação modular básica
* com.br.funcionalidades.Telas visuais organizadas
* Classe IO funcionando como utilitário

### ✔ Arquitetura bem encaminhada

* Módulos têm responsabilidade clara
* Produto encapsulado corretamente
* Estrutura próxima de um MVC simples
* Acoplamento baixo entre Produto e outros sistemas

---

# 🚧 **O que falta implementar (PENDÊNCIAS)**

Esses são os **pontos que precisam ser feitos / revisados**:

---

## ❗ 1. Corrigir método de remover estoque

Atualmente:

```java
produto.adicionarEstoque(this.quantidade);
```

O correto é:

```java
produto.removerEstoque(this.quantidade);
```

---

## ❗ 2. Implementar a opção "4" do menu

Criar função para calcular:

```
valorTotal = quantidade * precoUnitario
```

Sugestão: método no Produto:

```java
public double calcularValorTotal() 
```

E exibir na tela.

---

## ❗ 3. Implementar a opção "3" do menu (remover estoque)

A lógica está escrita, mas **não está conectada ao menu**.

Falta no Main:

```java
case "3" -> {
    sistemaEstoque.reduzir(sistemaCadastro);
}
```

---

## ❗ 4. Validações de entrada

Adicionar regras como:

* impedir nome vazio
* impedir números negativos
* impedir cadastro sem preço
* impedir alterar estoque sem produto cadastrado

---

## ❗ 5. Finalizar e organizar a estrutura de pacotes

Sugestão profissional:

```
com.br.model       → Produto
com.br.system      → Cadastro, Estoque
com.br.ui          → com.br.funcionalidades.Telas
com.br.util        → IO
```

---

# 🚀 **Próximos passos recomendados**

✔ Criar um método central `Produto.calcularValorTotal()`
✔ Encapsular impressão dentro de com.br.funcionalidades.Telas
✔ Criar classe Menu separada (boa prática)
✔ Criar testes unitários (JUnit) para Produto
✔ Criar mensagens de erro melhores
✔ Criar logs internos (opcional)

---

Se quiser, eu posso criar:
📁 um README completo já no formato para GitHub
📄 um diagrama UML
📦 uma reorganização completa do projeto por pacotes
🧪 uma suíte de testes JUnit
🧱 uma versão orientada a serviços (mais profissional)

Só pedir.
# ProjetoPOO-DesenvolvedorJavaSenai
