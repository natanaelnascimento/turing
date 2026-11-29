package biblioteca;

import java.util.ArrayList;
import java.util.Collections;

import pessoas.*;
import extra.Excecao.PrazoInvalidoException;
import extra.Excecao.*;

public class Biblioteca {

	public Biblioteca() {
		addAdminAccount();
	}

	private String nome = "";
	private int prazoDoEmprestimo = 15;
	private String senhaPadrao = "Abc!1234";
	private int quantidadeMaximaEmrpestimo = 5;
	private boolean mostrarTela = true;

	private Usuario usuarioLogado;

	private ArrayList<Autor> autores = new ArrayList<Autor>();
	private ArrayList<Editora> editoras = new ArrayList<Editora>();
	private ArrayList<Obra> obras = new ArrayList<Obra>();
	private ArrayList<Tipo> tipos = new ArrayList<Tipo>();
	private ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
	private ArrayList<Emprestimo> emprestimos = new ArrayList<Emprestimo>();

	public void setNome(String nome) throws Exception {
		if (extra.Validacao.validarNomeGer(nome)) {
			this.nome = nome;
		}
	}

	public void setPrazoDoEmprestimo(String prazo) throws Exception {
		try {
			prazoDoEmprestimo = Integer.parseInt(prazo);
		} catch (Exception e) {
			throw new PrazoInvalidoException();
		}
	}

	public void setSenhaPadrao(String senha) throws Exception {
		if (extra.Validacao.validarSenha(senha)) {
			senhaPadrao = senha;
		}
	}

	public void setQuantidadeMaximaEmprestimo(String quantidade)
			throws Exception {
		try {
			quantidadeMaximaEmrpestimo = Integer.parseInt(quantidade);
		} catch (Exception e) {
			throw new QuantidadeInvalidaException();
		}
	}

	public void setMostrarTela(boolean mostrar) {
		mostrarTela = mostrar;
	}

	public String getNome() {
		return nome;
	}

	public Usuario getUsuarioLogado() {
		return usuarioLogado;
	}

	public int getQuantidadeDeObras() {
		return obras.size();
	}

	public int getQuantidadeDeEditoras() {
		return editoras.size();
	}

	public int getQuantidadeDeAutores() {
		return autores.size();
	}

	public int getQuantidadeDeTipos() {
		return tipos.size();
	}

	public int getQuantidadeDeUsuarios() {
		return usuarios.size();
	}

	public int getQuantidadeDeEmprestimos() {
		return emprestimos.size();
	}

	public int getQuantidadeDeEmprestimosAtivos() {
		int temp = 0;
		for (Emprestimo temp2 : emprestimos) {
			if (temp2.ativo()) {
				temp++;
			}
		}
		return temp;
	}

	public int getPrazoDoEmprestimo() {
		return prazoDoEmprestimo;
	}

	public int getQuantidadeMaximaEmprestimo() {
		return quantidadeMaximaEmrpestimo;
	}

	public String getSenhaPadrao() {
		return senhaPadrao;
	}

	public ArrayList<Emprestimo> getEmprestimos() {
		ArrayList<Emprestimo> temp = emprestimos;
		Collections.sort(temp);
		return temp;
	}

	public ArrayList<Usuario> getUsuarios() {
		ArrayList<Usuario> temp = usuarios;
		Collections.sort(temp);
		return temp;
	}

	public ArrayList<Autor> getAutores() {
		ArrayList<Autor> temp = autores;
		Collections.sort(temp);
		return temp;
	}

	public ArrayList<Editora> getEditoras() {
		ArrayList<Editora> temp = editoras;
		Collections.sort(temp);
		return temp;
	}

	public ArrayList<Obra> getObras() {
		ArrayList<Obra> temp = obras;
		Collections.sort(temp);
		return temp;
	}

	public ArrayList<Tipo> getTipos() {
		ArrayList<Tipo> temp = tipos;
		Collections.sort(temp);
		return temp;
	}

	public boolean mostrarTela() {
		return mostrarTela;
	}

	public void addAutor(Autor autor) throws Exception {
		if (extra.Validacao.validarAutor(autores, autor)) {
			autores.add(autor);
		}
	}

	public void addEditora(Editora editora) throws Exception {
		if (extra.Validacao.validarEditora(editoras, editora)) {
			editoras.add(editora);
		}
	}

	public void addObra(Obra obra) throws Exception {
		if (extra.Validacao.validarObra(obras, obra)) {
			obras.add(obra);
		}
	}

	public void addTipo(Tipo tipo) throws Exception {
		if (extra.Validacao.validarTipo(tipos, tipo)) {
			tipos.add(tipo);
		}
	}

	public void addUsuario(Usuario usuario) throws Exception {
		if (extra.Validacao.validarUsuario(usuarios, usuario)) {
			usuario.definirSenhaInicial(senhaPadrao, senhaPadrao);
			usuarios.add(usuario);
		}
	}

	public ArrayList<Autor> buscarAutor(String nome) throws Exception {
		if (nome != null) {
			if (nome.length() > 1) {
				ArrayList<Autor> temp = new ArrayList<Autor>();
				for (Autor temp2 : autores) {
					if (temp2.getAbrName().toLowerCase()
							.contains(nome.toLowerCase())) {
						temp.add(temp2);
					}
				}
				if (temp.size() > 0) {
					Collections.sort(temp);
					return temp;
				}
				throw new AutorNaoEncontradoException();
			}
		}
		throw new NomeInvalidoException();
	}

	public Autor localizarAutor(int codigo) throws Exception {
		for (Autor temp : autores) {
			if (temp.getCodigo() == codigo) {
				return temp;
			}
		}
		throw new AutorNaoEncontradoException();
	}

	public ArrayList<Editora> buscarEditora(String nome) throws Exception {
		if (nome != null) {
			if (nome.length() > 1) {
				ArrayList<Editora> temp = new ArrayList<Editora>();
				for (Editora temp2 : editoras) {
					if (temp2.getNome().toLowerCase()
							.contains(nome.toLowerCase())) {
						temp.add(temp2);
					}
				}
				if (temp.size() > 0) {
					Collections.sort(temp);
					return temp;
				}
				throw new EditoraNaoEncontradaException();
			}
		}
		throw new TextoInvalidoConsultaException();
	}

	public Editora localizarEditora(int codigo) throws Exception {
		for (Editora temp : editoras) {
			if (temp.getCodigo() == codigo) {
				return temp;
			}
		}
		throw new EditoraNaoEncontradaException();
	}

	public ArrayList<Obra> buscarObra(String titulo) throws Exception {
		if (titulo != null) {
			if (titulo.length() > 1) {
				ArrayList<Obra> temp = new ArrayList<Obra>();
				for (Obra temp2 : obras) {
					if (temp2.getTitulo().toLowerCase()
							.contains(titulo.toLowerCase())) {
						temp.add(temp2);
					}
				}
				if (temp.size() > 0) {
					Collections.sort(temp);
					return temp;
				}
				throw new ObraNaoEncontradaException();
			}
		}
		throw new TextoInvalidoConsultaException();
	}

	public ArrayList<Obra> buscarObraDescricao(String descricao)
			throws Exception {
		if (descricao != null) {
			if (descricao.length() > 5) {
				ArrayList<Obra> temp = new ArrayList<Obra>();
				for (Obra temp2 : obras) {
					if (temp2.getDescricao().toLowerCase()
							.contains(descricao.toLowerCase())) {
						temp.add(temp2);
					}
				}
				if (temp.size() > 0) {
					Collections.sort(temp);
					return temp;
				}
				throw new ObraNaoEncontradaException();
			}
		}
		throw new TextoInvalidoConsultaException();
	}

	public ArrayList<Obra> buscarObraAno(String ano) throws Exception {
		if (extra.Validacao.validarAno(ano)) {
			ArrayList<Obra> temp = new ArrayList<Obra>();
			for (Obra temp2 : obras) {
				if (temp2.getAno().toLowerCase().equals(ano.toLowerCase())) {
					temp.add(temp2);
				}
			}
			if (temp.size() > 0) {
				Collections.sort(temp);
				return temp;
			}
			throw new ObraNaoEncontradaException();

		}
		throw new AnoInvalidoException();
	}

	public ArrayList<Obra> buscarObraEditora(String editora) throws Exception {
		if (editora != null) {
			if (editora.length() > 2) {
				ArrayList<Obra> temp = new ArrayList<Obra>();
				for (Obra temp2 : obras) {
					if (temp2.getEditora().getNome().toLowerCase()
							.contains(editora.toLowerCase())) {
						temp.add(temp2);
					}
				}
				if (temp.size() > 0) {
					Collections.sort(temp);
					return temp;
				}
				throw new ObraNaoEncontradaException();
			}
		}
		throw new TextoInvalidoConsultaException();
	}

	public Obra localizarObra(int codigo) throws Exception {
		for (Obra temp : obras) {
			if (temp.getCodigo() == codigo) {
				return temp;
			}
		}
		throw new ObraNaoEncontradaException();
	}

	public ArrayList<Tipo> buscarTipo(String nome) throws Exception {
		if (nome != null) {
			if (nome.length() > 1) {
				ArrayList<Tipo> temp = new ArrayList<Tipo>();
				for (Tipo temp2 : tipos) {
					if (temp2.getNome().toLowerCase()
							.contains(nome.toLowerCase())) {
						temp.add(temp2);
					}
				}
				if (temp.size() > 0) {
					Collections.sort(temp);
					return temp;
				}
				throw new TipoNaoEncontradoException();
			}
		}
		throw new TextoInvalidoConsultaException();
	}

	public Tipo localizarTipo(int codigo) throws Exception {
		for (Tipo temp : tipos) {
			if (temp.getCodigo() == codigo) {
				return temp;
			}
		}
		throw new TipoNaoEncontradoException();
	}

	public ArrayList<Emprestimo> buscarEmprestimo(String nomeDoUsuario)
			throws Exception {
		if (nomeDoUsuario != null) {
			if (nomeDoUsuario.length() > 1) {
				ArrayList<Emprestimo> temp = new ArrayList<Emprestimo>();
				for (Emprestimo temp2 : emprestimos) {
					if (temp2.getUsuario().getNome().toLowerCase()
							.contains(nomeDoUsuario.toLowerCase())) {
						temp.add(temp2);
					}
				}
				if (temp.size() > 0) {
					Collections.sort(temp);
					return temp;
				}
				throw new EmprestimoNaoEncontradoException();
			}
		}
		throw new TextoInvalidoConsultaException();
	}

	public Emprestimo localizarEmprestimo(int codigo) throws Exception {
		for (Emprestimo temp : emprestimos) {
			if (temp.getCodigo() == codigo) {
				return temp;
			}
		}
		throw new ObraNaoEncontradaException();
	}

	public ArrayList<Usuario> buscarUsuario(String nome) throws Exception {
		if (nome != null) {
			if (nome.length() > 1) {
				ArrayList<Usuario> temp = new ArrayList<Usuario>();
				for (Usuario temp2 : usuarios) {
					if (temp2.getNome().toLowerCase()
							.contains(nome.toLowerCase())) {
						temp.add(temp2);
					}
				}
				if (temp.size() > 0) {
					Collections.sort(temp);
					return temp;
				}
				throw new UsuarioNaoEncontradoException();
			}
		}
		throw new TextoInvalidoConsultaException();
	}

	public Usuario localizarUsuario(int codigo) throws Exception {
		for (Usuario temp : usuarios) {
			if (temp.getCodigo() == codigo) {
				return temp;
			}
		}
		throw new UsuarioNaoEncontradoException();
	}

	public Usuario localizarUsuarioLogin(String login) throws Exception {
		for (Usuario temp : usuarios) {
			if (temp.getLogin().toLowerCase().equals(login.toLowerCase())) {
				return temp;
			}
		}
		throw new UsuarioNaoEncontradoException();
	}

	public boolean excluirAutor(Autor autor) throws Exception {
		if (extra.Validacao.validarExclusaoAutor(autores, autor)) {
			for (Obra temp : obras) {
				if (temp.getAutor().equals(autor)) {
					throw new AutorUsadoException();
				}
			}
			autores.remove(autor);
			return true;
		}
		return false;
	}

	public boolean excluirEditora(Editora editora) throws Exception {
		if (extra.Validacao.validarExclusaoEditora(editoras, editora)) {
			for (Obra temp : obras) {
				if (temp.getEditora().equals(editora)) {
					throw new EditoraUsadaException();
				}
			}
			autores.remove(editora);
			return true;
		}
		return false;
	}

	public boolean excluirObra(Obra obra) throws Exception {
		if (extra.Validacao.validarExclusaoObra(obras, obra)) {
			for (Emprestimo temp : emprestimos) {
				if (temp.ativo()) {
					if (temp.getObras().contains(obra)) {
						throw new ObraUsadaException();
					}
				}
			}
			for (Emprestimo temp2 : emprestimos) {
				if (!temp2.ativo()) {
					if (temp2.getObrasFull().contains(obra)) {
						temp2.getObrasFull().remove(obra);
					}
				}
			}
			autores.remove(obra);
			return true;
		}
		return false;
	}

	public boolean excluirTipo(Tipo tipo) throws Exception {
		if (extra.Validacao.validarExclusaoTipo(tipos, tipo)) {
			for (Obra temp : obras) {
				if (temp.getTipo().equals(tipo)) {
					throw new TipoUsadoException();
				}
			}
			autores.remove(tipo);
			return true;
		}
		return false;
	}

	public boolean excluirUsuario(Usuario usuario) throws Exception {
		if (extra.Validacao.validarExclusaoUsuario(usuarios, usuario)) {
			if (!usuario.getLogin().equals("admin")) {
				if (!usuario.equals(usuarioLogado)) {
					for (Emprestimo temp2 : emprestimos) {
						if (temp2.getUsuario().equals(usuario)) {
							if (temp2.ativo()) {
								throw new UsuarioUsadoException();
							} else {
								temp2.excluirUsuario();
								usuarios.remove(usuario);
								return true;
							}
						}
					}
				}
				throw new ExcluirUsuarioLogadoException();
			}
			throw new ExcluirAdminException();
		}
		return false;
	}

	public boolean emprestar(Usuario usuario, Emprestimo emprestimo)
			throws Exception {
		if ((extra.Validacao.validarUsuario(usuario))
				&& (extra.Validacao.validarEmprestimo(emprestimo))) {
			usuario.addEmprestimo(emprestimo);
			emprestimos.add(emprestimo);
			emprestimo.realizarEmprestimo();
			for (Obra temp : emprestimo.getObras()) {
				temp.emprestar();
			}
			return true;
		}
		return false;
	}

	public boolean logar(String login, String senha) throws Exception {
		if ((login != null) && (senha != null)) {
			if ((login.length() > 0) && (senha.length() > 0)) {
				for (Usuario temp : usuarios) {
					if (temp.getLogin().toLowerCase()
							.equals(login.toLowerCase())) {
						if (temp.autenticar(senha)) {
							usuarioLogado = temp;
							return true;
						}
					}
				}
				throw new UsuarioNaoEncontradoException();
			}
		}
		throw new LoginSenhaInvalidosException();
	}

	public boolean logoff() throws Exception {
		if (usuarioLogado != null) {
			usuarioLogado = null;
			return true;
		} else {
			throw new LogoffInvalidoException();
		}
	}

	public boolean loginDisponivel(String login) throws Exception {
		if (extra.Validacao.validarLogin(login)) {
			for (Usuario temp : usuarios) {
				if (temp.getLogin().toLowerCase().equals(login.toLowerCase())) {
					throw new LoginIndisponivelException();
				}
			}
			return true;
		}
		throw new LoginInvalidoException();
	}

	public boolean loginDisponivel(String login, Usuario usuario)
			throws Exception {
		if (extra.Validacao.validarUsuario(usuario)) {
			if (extra.Validacao.validarLogin(login)) {
				for (Usuario temp : usuarios) {
					if ((temp.getLogin().toLowerCase().equals(login
							.toLowerCase()))
							&& (!(temp.getLogin().toLowerCase().equals(usuario
									.getLogin().toLowerCase())))) {
						throw new LoginIndisponivelException();
					}
				}
				return true;
			}
			throw new LoginInvalidoException();
		}
		throw new UsuarioInvalidoException();
	}

	private void addAdminAccount() {
		usuarios.add(Administrador.getAdminAccount());
	}
}
