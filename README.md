# Turing

Aplicativo desktop em Java Swing para gerenciar o acervo e a circulação de obras de uma biblioteca. O Turing separa as rotinas de administração das consultas dos leitores: administradores mantêm o catálogo e os usuários, configuram as regras de empréstimo, registram retiradas e devoluções e acompanham a disponibilidade; leitores pesquisam o acervo e consultam os próprios empréstimos.

O projeto foi desenvolvido em 2012 por Natanael Santos do Nascimento e Jonnatas Dias de Lima para a disciplina de Programação Orientada a Objetos do curso de Ciência da Computação da Universidade Federal de Sergipe (UFS), sob orientação do professor Alisson Linhares. Esta publicação tem como base a versão 1.1.1 do projeto acadêmico.

![Tela Ver obras com o catálogo de demonstração do Turing](docs/acervo.png)

## Funcionalidades

- Cadastro e manutenção de obras, autores, editoras, tipos de obra e usuários.
- Consulta do acervo por título, descrição, editora ou ano, com detalhes e disponibilidade dos exemplares.
- Registro de empréstimos com prazo de devolução e limite de obras configuráveis.
- Registro de devoluções totais ou parciais e acompanhamento de empréstimos ativos e atrasados.
- Acesso do leitor à própria lista de empréstimos e aos dados do acervo.

## Compilar e executar

Use um JDK 17 ou superior, Maven 3.9 e um ambiente gráfico. Execute os comandos na pasta do projeto.

```sh
mvn clean package
java -jar target/turing.jar
```

Em uma IDE Java com suporte a Maven, importe a pasta pelo `pom.xml` e execute a classe `Turing`. A interface usa o Swing do próprio JDK.

## Testar um empréstimo e uma devolução

1. Clique em **Iniciar** e entre com o login `admin` e a senha `admin` da conta de demonstração.
2. No menu **Cadastro**, cadastre um autor, uma editora e o tipo de obra `Livro`.
3. Em **Cadastro → Cadastrar obra**, selecione o autor, a editora e o tipo criados. Informe o título, a localização, o código da obra e a quantidade de exemplares. Marque a opção que permite o empréstimo.
4. Em **Cadastro → Cadastrar usuario**, crie um leitor com dados de teste. Preencha nome, telefone, e-mail, login, CPF e instituição. Para testar, use o telefone `00000000000`, o e-mail `leitor@exemplo.test` e o CPF de exemplo `123.456.789-09`.
5. Em **Emprestimo → Novo emprestimo**, selecione o leitor, adicione a obra e finalize. Confira o registro em **Dados → Ver emprestimos**.
6. Em **Emprestimo → Devolver obra**, selecione o leitor, mova a obra para a lista de devolução e clique em **Devolver selecionadas**.

A demonstração começa com o acervo vazio. O Turing mantém os dados em memória durante a execução e reinicia o acervo quando o aplicativo é fechado e aberto novamente.

## Licença

O código e os recursos originais do Turing são distribuídos sob a [licença Apache 2.0](LICENSE). Os ícones Silk de Mark James são distribuídos sob CC BY 2.5, com atribuição e termos no arquivo [NOTICE](NOTICE).
