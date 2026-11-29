package pessoas;

import extra.Excecao.ContaBloqueadaException;
import extra.Excecao.ContaNaoBloqueadaException;
import extra.Excecao.OperacaoAdminException;

public class Administrador extends Usuario {

	public Administrador(String nome, String telefone, String email,
			String cpf, String login) throws Exception {
		super(nome, telefone, email, cpf, login);
		if(count == 0) {
			codigo = 0;
		} else {
			codigo = extra.Gerador.codeGenerator();
		}
		count++;
	}

	private Administrador() {
	}

	public static Administrador getAdminAccount() {
		Administrador temp = new Administrador();
		temp.nome = "Conta principal de Administrador";
		temp.comentarios = "##Conta principal de administrador##\nEsta conta e a conta principal de administrador, criada automaticamente pelo TURING.\nEla pode ser usada para realizar todas as tarefas do software, mas nenhuma de suas informacoes pode ser modificada.\nE aconselhavel que nao se use ela para Emprestimos, nem para nenhuma das outras tarefas, a nao ser para cadastrar o primeiro Administrador do sistema. E aconselhavel tambem, por questoes de seguranca, que a senha seja alterada no primero acesso.";
		temp.login = "admin";
		temp.senha = "admin";
		return temp;
	}

	public boolean autenticar(String senha) throws Exception {
		if (!bloqueado()) {
			if (!login.equals("admin")) {
				tentativas++;
				if (extra.Validacao.validarSenhaConferir(senha, this.senha)) {
					tentativas = 0;
					senhaRedefinida = false;
					return true;
				}
			} else {
				if (extra.Validacao.validarSenhaConferir(senha, this.senha)) {
					return true;
				}
			}
			return false;
		}
		throw new ContaBloqueadaException();
	}

	public boolean definirSenhaInicial(String senha, String repetirSenha)
			throws Exception {
		if (!login.equals("admin")) {
			if (extra.Validacao.validarSenha(senha, repetirSenha)) {
				if ((bloqueado()) || (!senhaRedefinida)) {
					senhaRedefinida = true;
					this.senha = senha;
					tentativas = 0;
					return true;
				}
			}
			throw new ContaNaoBloqueadaException();
		}
		throw new OperacaoAdminException();
	}

}
