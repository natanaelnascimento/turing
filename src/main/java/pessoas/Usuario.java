package pessoas;

import java.util.ArrayList;
import biblioteca.*;
import biblioteca.Emprestimo.ObraEmprestada;
import extra.Validacao;
import extra.Excecao.*;

public class Usuario implements Comparable {

	public Usuario(String nome, String telefone, String email, String login,
			String cpf) throws Exception {
		setNome(nome);
		setTelefone(telefone);
		setEmail(email);
		setCpf(cpf);
		setLogin(login);
		codigo = extra.Gerador.codeGenerator();
	}

	protected Usuario() {
	}

	public static final int CPF_SEM_FORMATACAO = 0;
	public static final int CPF_FORMATADO = 1;
	public static final int INCLUIR_COMENTARIOS = 0;
	public static final int SEM_COMENTARIOS = 1;

	protected static int count = 0;

	protected byte tentativas = 0;
	private final byte MAX_TENTATIVAS = 3;
	protected boolean senhaRedefinida = false;

	protected String nome = "";
	private String matricula = "";
	private String telefone = "";
	private String email = "";
	protected String cpf = "";
	private String nomeInstituicao = "";
	protected String comentarios = "";

	protected long codigo;

	protected String login = "";
	protected String senha = "";

	private ArrayList<Emprestimo> emprestimos = new ArrayList<Emprestimo>();

	public void setNome(String nome) throws Exception {
		if (extra.Validacao.validarNome(nome)) {
			this.nome = nome.trim();
		}
	}

	public void setMatricula(String matricula) throws Exception {
		if (extra.Validacao.validarMatricula(matricula)) {
			this.matricula = matricula;
		}
	}

	public void setTelefone(String telefone) throws Exception {
		if (extra.Validacao.validarTelefone(telefone)) {
			this.telefone = telefone;
		}
	}

	public void setEmail(String email) throws Exception {
		if (extra.Validacao.validarEmail(email)) {
			this.email = email;
		}
	}

	public void setCpf(String cpf) throws Exception {
		if (extra.Validacao.validarCpf(cpf)) {
			this.cpf = Validacao.refreshCpf(cpf);
		}
	}

	public void setLogin(String login) throws Exception {
		if (extra.Validacao.validarLogin(login)) {
			this.login = login;
		}
	}

	public void setComentarios(String comentarios) throws Exception {
		if (extra.Validacao.validarComentario(comentarios)) {
			this.comentarios = comentarios;
		}
	}

	public void setNomeInstituicao(String nome) throws Exception {
		if (extra.Validacao.validarNomeInstituicao(nome)) {
			this.nomeInstituicao = nome;
		}
	}

	public String getNome() {
		return nome;
	}

	public String getMatricula() {
		return matricula;
	}

	public String getTelefone() {
		return telefone;
	}

	public String getEmail() {
		return email;
	}

	public String getNomeInstituicao() {
		return nomeInstituicao;
	}

	public String getComentarios() {
		return comentarios;
	}

	public String getCpf(int indice) {
		String temp = "";
		if (cpf.length() > 0) {
			if (indice == CPF_FORMATADO) {
				temp = cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "."
						+ cpf.substring(6, 9) + "-" + cpf.substring(9, 11);
			} else if (indice == CPF_SEM_FORMATACAO) {
				temp = cpf;
			}
		}
		return temp;
	}

	public long getCodigo() {
		return codigo;
	}

	public String getLogin() {
		return login;
	}

	public byte getTentativas() {
		return tentativas;
	}

	public String getInformacoes(int indice) {
		String tipoDeUsuario = "";
		if (this instanceof Administrador) {
			tipoDeUsuario = "Administrador";
		} else if (this instanceof Usuario) {
			tipoDeUsuario = "Usuario padrao";
		}
		String temp = "CODIGO: " + codigo + "\n" + "NOME: " + nome + "\n"
				+ "TELEFONE: " + telefone + "\n" + "EMAIL: " + email + "\n"
				+ "LOGIN: " + login + "\n" + "CPF: " + getCpf(CPF_FORMATADO)
				+ "\n" + "INSTITUICAO: " + nomeInstituicao + "\n"
				+ "MATRICULA: " + matricula + "\n\n" + "TIPO DE CONTA: "
				+ tipoDeUsuario;
		if (indice == INCLUIR_COMENTARIOS) {
			temp += "\n\nCOMENTARIOS:\n" + comentarios;
		}
		return temp;
	}

	public byte getTentativasRestantes() {
		return (byte) (MAX_TENTATIVAS - tentativas);
	}

	public ArrayList<Emprestimo> getEmprestimos() {
		return emprestimos;
	}

	public ArrayList<Obra> getObrasEmPosse() {
		ArrayList<Obra> temp = new ArrayList<Obra>();
		for (Emprestimo temp2 : emprestimos) {
			if (temp2.ativo()) {
				for (Obra temp3 : temp2.getObrasNaoDevolvidas()) {
					temp.add(temp3);
				}
			}
		}
		return temp;
	}

	public ArrayList<Obra> getObrasEmAtrazo() {
		ArrayList<Obra> temp = new ArrayList<Obra>();
		for (Emprestimo temp2 : emprestimos) {
			if (temp2.ativo()) {
				for (Obra temp3 : temp2.getObrasAtrasadas()) {
					temp.add(temp3);
				}
			}
		}
		return temp;
	}

	public void addEmprestimo(Emprestimo emprestimo) throws Exception {
		if (extra.Validacao.validarEmprestimo(emprestimos, emprestimo)) {
			emprestimos.add(emprestimo);
		}
	}

	public boolean devolver(int codigo) throws Exception {
		if (extra.Validacao.validarEmprestimosAtivos(emprestimos)) {
			for (Emprestimo temp : emprestimos) {
				if (temp.ativo()) {
					if (temp.devolver(codigo)) {
						return true;
					}
				}
			}
		}
		return false;
	}

	public boolean devolver(Obra obra) throws Exception {
		if (extra.Validacao.validarEmprestimosAtivos(emprestimos)) {
			for (Emprestimo temp : emprestimos) {
				if (temp.ativo()) {
					if (temp.devolver(obra)) {
						return true;
					}
				}
			}
		}
		return false;
	}

	public boolean definirSenhaInicial(String senha, String repetirSenha)
			throws Exception {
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

	public boolean alterarSenha(String senha, String repetirSenha,
			String senhaAtual) throws Exception {
		if (!bloqueado()) {
			if (extra.Validacao.validarSenha(senha, repetirSenha)) {
				if (extra.Validacao
						.validarSenhaConferir(senhaAtual, this.senha)) {
					this.senha = senha;
					tentativas = 0;
					return true;
				}
			}
		}
		throw new ContaBloqueadaException();
	}

	public boolean autenticar(String senha) throws Exception {
		if (!bloqueado()) {
			tentativas++;
			if (extra.Validacao.validarSenhaConferir(senha, this.senha)) {
				tentativas = 0;
				return true;
			}
			return false;
		}
		throw new ContaBloqueadaException();
	}

	public boolean bloqueado() {
		return !(tentativas < MAX_TENTATIVAS);
	}

	public int compareTo(Object arg0) {
		if (arg0 instanceof Usuario) {
			Usuario temp = (Usuario) arg0;
			return nome.compareTo(temp.getNome());
		}
		return 0;
	}
}
