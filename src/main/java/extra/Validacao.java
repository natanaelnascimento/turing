package extra;

import java.text.Normalizer;
import java.util.ArrayList;

import pessoas.*;
import extra.Excecao.LoginSenhaInvalidosException;
import extra.Excecao.NomeInvalidoException;
import extra.Excecao.*;
import biblioteca.*;

public abstract class Validacao {

	public static boolean validarNome(String nome) throws Exception {
		if (nome != null) {
			String temp = nome.trim();
			if (temp.length() > 5) {
				return true;
			}
		}
		throw new NomeInvalidoException();
	}

	public static boolean validarNomeGer(String nome) throws Exception {
		if (nome != null) {
			String temp = nome.trim();
			if (temp.length() > 3) {
				return true;
			}
		}
		throw new NomeInvalidoException();
	}

	public static boolean validarTitulo(String titulo) throws Exception {
		if (titulo != null) {
			String temp = titulo.trim();
			if (temp.length() > 1) {
				return true;
			}
		}
		throw new TituloInvalidoException();
	}

	public static boolean validarLocalizacao(String localizacao)
			throws Exception {
		if (localizacao != null) {
			String temp = localizacao.trim();
			if (temp.length() > 0) {
				return true;
			}
		}
		throw new LocalizacaoInvalidaException();
	}

	public static boolean validarAutor(Autor autor) throws Exception {
		if (autor != null) {
			return true;
		}
		throw new AutorInvalidoException();
	}

	public static boolean validarUsuario(Usuario usuario) throws Exception {
		if (usuario != null) {
			return true;
		}
		throw new UsuarioInvalidoException();
	}

	public static boolean validarAno(String ano) throws Exception {
		if (ano != null) {
			if(ano.equals("")) {
				return true;
			}
			try {
				int temp = Integer.parseInt(ano);
				if ((temp > 0)
						&& (temp <= java.util.Calendar.getInstance().get(
								java.util.Calendar.YEAR))) {
					return true;
				}
			} catch (Exception e) {
				throw new AnoInvalidoException();
			}
		}
		throw new AnoInvalidoException();
	}

	public static boolean validarEdicao(String edicao) throws Exception {
		if (edicao != null) {
			if(edicao.equals("")) {
				return true;
			}
			try {
				int temp = Byte.parseByte(edicao);
				if (temp > 0) {
					return true;
				}
			} catch (Exception e) {
				throw new EdicaoInvalidaException();
			}
		}
		throw new EdicaoInvalidaException();
	}

	public static boolean validarVolume(String volume) throws Exception {
		if (volume != null) {
			if(volume.equals("")) {
				return true;
			}
			try {
				int temp = Byte.parseByte(volume);
				if (temp > 0) {
					return true;
				}
			} catch (Exception e) {
				throw new VolumeInvalidoException();
			}
		}
		throw new VolumeInvalidoException();
	}

	public static boolean validarQuantidade(String quantidade) throws Exception {
		if (quantidade != null) {
			try {
				int temp = Integer.parseInt(quantidade);
				if (temp > 0) {
					return true;
				}
			} catch (Exception e) {
				throw new QuantidadeInvalidaException();
			}
		}
		throw new QuantidadeInvalidaException();
	}

	public static boolean validarEditora(Editora editora) throws Exception {
		if (editora != null) {
			return true;
		}
		throw new EditoraInvalidaException();
	}

	public static boolean validarNSerie(String nSerie) throws Exception {
		if (nSerie != null) {
			if(nSerie.equals("")) {
				return true;
			}
			try {
				String temp = nSerie.trim();
				Long.parseLong(temp);
				if (temp.length() > 0) {
					return true;
				}
			} catch (Exception e) {
				throw new NSerieInvalidoException();
			}
		}
		throw new NSerieInvalidoException();
	}

	public static boolean validarCodObra(String codObra) throws Exception {
		if (codObra != null) {
			String temp = codObra.trim();
			if (temp.length() > 0) {
				return true;
			}
		}
		throw new CodObraInvalidoException();
	}

	public static boolean validarTipo(Tipo tipo) throws Exception {
		if (tipo != null) {
			return true;
		}
		throw new TipoInvalidoException();
	}

	public static boolean validarComentario(String comentarios)
			throws Exception {
		if (comentarios != null) {
			return true;
		}
		throw new ComentarioInvalidoException();
	}

	public static boolean validarDescricao(String descricao) throws Exception {
		if (descricao != null) {
			return true;
		}
		throw new DescricaoInvalidaException();
	}

	public static boolean validarEmprestimo(int quantDisponivel,
			boolean emprestavel) throws Exception {
		if ((quantDisponivel > 0) && emprestavel) {
			return true;
		}
		throw new EmprestimoInvalidoException();
	}

	public static boolean validarEmprestimo(Emprestimo emprestimo)
			throws Exception {
		if (emprestimo != null) {
			if (emprestimo.getQuantidadeDeObras() > 0) {
				return true;
			}
		}
		throw new EmprestimoNaoConcluidoException();
	}

	public static boolean validarObra(Obra obra) throws Exception {
		if (obra != null) {
			return true;
		}
		throw new ObraInvalidaException();
	}

	public static boolean validarDevolucao(int quantEmprestada)
			throws Exception {
		if (quantEmprestada > 0) {
			return true;
		}
		throw new DevolucaoInvalidaException();
	}

	public static boolean validarMatricula(String matricula) throws Exception {
		if (matricula != null) {
			if(matricula.equals("")) {
				return true;
			}
			if (matricula.length() > 3) {
				try {
					Long.parseLong(matricula);
				} catch (Exception e) {
					throw new MatriculaInvalidaException();
				}
				return true;
			}
		}
		throw new MatriculaInvalidaException();
	}

	public static boolean validarTelefone(String telefone) throws Exception {
		if (telefone != null) {
			if ((telefone.length() == 10) || (telefone.length() == 11)) {
				try {
					Long.parseLong(telefone);
				} catch (Exception e) {
					throw new TelefoneInvalidoException();
				}
				return true;
			}
		}
		throw new TelefoneInvalidoException();
	}

	public static boolean validarEmail(String email) throws Exception {
		if (email != null) {
			String temp = email.trim();
			if ((!possuiEspecial(temp)) && (temp.indexOf('@') > 2)
					&& (temp.indexOf('.') > temp.indexOf('@') + 2)
					&& (temp.indexOf('.') < temp.length() - 2)
					&& (temp.indexOf(' ') == -1)) {
				return true;
			}
		}
		throw new EmailInvalidoException();
	}

	public static boolean validarCpf(String cpf) throws Exception {
		if (cpf != null) {
			// Parte 1
			String temp = refreshCpf(cpf);
			if ((temp.length() != 11)
					|| (temp.equals("00000000000")
							|| temp.equals("11111111111")
							|| temp.equals("22222222222")
							|| temp.equals("33333333333")
							|| temp.equals("44444444444")
							|| temp.equals("55555555555")
							|| temp.equals("66666666666")
							|| temp.equals("77777777777")
							|| temp.equals("88888888888") || temp
								.equals("99999999999"))) {
				throw new CpfInvalidoException();
			}
			try {
				// Parte 2
				int soma1 = 0;
				int peso = 10;
				for (int i = 0; i < 9; i++) {
					soma1 = soma1 + (((int) (temp.charAt(i) - 48)) * peso);
					peso--;
				}
				int resto = 11 - (soma1 % 11);
				char digito1;
				if ((resto == 10) || (resto == 11)) {
					digito1 = '0';
				} else {
					digito1 = (char) (resto + 48);
				}
				// Parte 3
				int soma2 = 0;
				peso = 11;
				for (int i = 0; i < 10; i++) {
					soma2 = soma2 + (((int) (temp.charAt(i) - 48)) * peso);
					peso = peso - 1;
				}
				char digito2;
				resto = 11 - (soma2 % 11);
				if ((resto == 10) || (resto == 11)) {
					digito2 = '0';
				} else {
					digito2 = (char) (resto + 48);
				}
				// Parte 4
				if ((digito1 == temp.charAt(9)) && (digito2 == temp.charAt(10))) {
					return (true);
				}
			} catch (Exception e) {
				throw new CpfInvalidoException();
			}
		}
		throw new CpfInvalidoException();
	}

	public static boolean validarLogin(String login) throws Exception {
		if (login != null) {
			String temp = login.trim();
			if ((temp.length() > 2) && (temp.length() < 16)
					&& (!possuiEspecialFull(temp))) {
				return true;
			}
		}
		throw new LoginInvalidoException();
	}

	public static boolean validarSenha(String senha) throws Exception {
		if (senha != null) {
			if ((senha.length() > 5) && (senha.length() < 13)
					&& (possuiEspecial(senha)) && (possuiNumerico(senha))
					&& (possuiMinuscula(senha)) && (possuiMaiuscula(senha))) {
				return true;
			}
		}
		throw new SenhaInvalidaException();
	}

	public static boolean validarSenha(String senha, String repetirSenha)
			throws Exception {
		if ((senha != null) && (repetirSenha != null)) {
			if (validarSenha(senha)) {
				if (senha.equals(repetirSenha)) {
					return true;
				}
				throw new SenhasDiferentesException();
			}
		}
		throw new SenhaInvalidaException();
	}

	public static boolean validarSenhaConferir(String senha, String senhaAtual)
			throws Exception {
		if ((senha != null) && (senhaAtual != null)) {
			if (senha.equals(senhaAtual)) {
				return true;
			}
			throw new SenhaErradaException();
		}
		throw new SenhaInvalidaException();
	}

	public static boolean validarPrazo(int prazo) throws Exception {
		if (prazo > 0) {
			return true;
		}
		throw new PrazoInvalidoException();
	}

	public static boolean validarQuantidadeMaxima(int quant_maxima)
			throws Exception {
		if (quant_maxima > 0) {
			return true;
		}
		throw new QuantidadeMaximaInvalidaException();
	}

	public static boolean validarLogon(String login, String senha)
			throws Exception {
		if ((login != null) && (senha != null)) {
			if ((login.length() > 0) && (senha.length() > 0)) {
				return true;
			}
		}
		throw new LoginSenhaInvalidosException();
	}

	public static boolean validarAutor(ArrayList<Autor> lista, Autor autor)
			throws Exception {
		if ((autor != null) && (lista != null)) {
			for (Autor temp : lista) {
				if (temp.getAbrName() == autor.getAbrName()) {
					throw new AutorExistenteException();
				}
			}
			return true;
		}
		throw new AutorInvalidoException();
	}

	public static boolean validarEditora(ArrayList<Editora> lista,
			Editora editora) throws Exception {
		if ((editora != null) && (lista != null)) {
			for (Editora temp : lista) {
				if (temp.getNome() == editora.getNome()) {
					throw new EditoraExistenteException();
				}
			}
			return true;
		}
		throw new EditoraInvalidaException();
	}

	public static boolean validarObra(ArrayList<Obra> lista, Obra obra)
			throws Exception {
		if ((obra != null) && (lista != null)) {
			for (Obra temp : lista) {
				if ((temp.getTitulo() == obra.getTitulo())
						&& (temp.getAutor().equals(obra.getAutor()))
						&& (temp.getVolume() == obra.getVolume())) {
					throw new ObraExistenteException();
				}
			}
			return true;
		}
		throw new ObraInvalidaException();
	}

	public static boolean validarObra(
			ArrayList<Emprestimo.ObraEmprestada> lista,
			Emprestimo.ObraEmprestada obra) throws Exception {
		if ((obra != null) && (lista != null)) {
			if (obra.getObra().emprestavel()) {
				for (Emprestimo.ObraEmprestada temp : lista) {
					if ((temp.getObra().getTitulo().equals(obra.getObra()
							.getTitulo()))
							&& (temp.getObra().getAutor().equals(obra.getObra()
									.getAutor()))
							&& (temp.getObra().getVolume().equals(obra.getObra()
									.getVolume()))
							&& (temp.getObra().getEdicao().equals(obra.getObra()
									.getEdicao()))) {
						throw new ObraExistenteException();
					}
				}
				return true;
			}
			throw new ObraNaoDisponivelException();
		}
		throw new ObraInvalidaException();
	}

	public static boolean validarObra(
			ArrayList<Emprestimo.ObraEmprestada> lista, int quant_maxima)
			throws Exception {
		if ((lista != null) && (validarQuantidadeMaxima(quant_maxima))) {
			if (lista.size() < quant_maxima) {
				return true;
			}
		}
		throw new ExcessoDeObrasException();
	}

	public static boolean validarTipo(ArrayList<Tipo> lista, Tipo tipo)
			throws Exception {
		if (tipo != null) {
			for (Tipo temp : lista) {
				if (temp.getNome().equals(tipo.getNome())) {
					throw new TipoExistenteException();
				}
			}
			return true;
		}
		throw new TipoInvalidoException();
	}

	public static boolean validarUsuario(ArrayList<Usuario> lista,
			Usuario usuario) throws Exception {
		if (usuario != null) {
			if (lista != null) {
				if (!lista.contains(usuario)) {
					for (Usuario temp : lista) {
						if (temp.getCpf(Usuario.CPF_SEM_FORMATACAO).equals(usuario.getCpf(Usuario.CPF_SEM_FORMATACAO))) {
							throw new CpfCadastradoException();
						}
						if (temp.getLogin().equals(usuario.getLogin())) {
							throw new UsuarioExistenteException();
						}
					}
					return true;
				}
				throw new UsuarioExistenteException();
			}
			throw new ModuloInvalidoException();
		}
		throw new UsuarioInvalidoException();
	}

	public static boolean validarEdicaoUsuario(ArrayList<Usuario> lista,
			Usuario usuario, Usuario usuarioAtual) throws Exception {
		if (usuario != null) {
			if (lista != null) {
				for (Usuario temp : lista) {
					if (!(temp.equals(usuarioAtual))) {
						if (temp.getCpf(Usuario.CPF_SEM_FORMATACAO).equals(usuario.getCpf(Usuario.CPF_SEM_FORMATACAO))) {
							throw new CpfCadastradoException();
						}
						if (temp.getLogin().equals(usuario.getLogin())) {
							throw new UsuarioExistenteException();
						}
					}
				}
				return true;
			}
			throw new ModuloInvalidoException();
		}
		throw new UsuarioInvalidoException();
	}

	public static boolean validarEmprestimo(ArrayList<Emprestimo> lista,
			Emprestimo emprestimo) throws Exception {
		if ((emprestimo != null) && (lista != null)) {
			if ((validarEmprestimo(emprestimo))
					&& (!lista.contains(emprestimo))) {
				return true;
			}
		}
		throw new EmprestimoNaoConcluidoException();
	}

	public static boolean validarEmprestimosAtivos(ArrayList<Emprestimo> lista)
			throws Exception {
		if (lista != null) {
			for (Emprestimo temp : lista) {
				if (temp.ativo()) {
					return true;
				}
			}
			throw new EmprestimosNaoAtivosException();
		}
		throw new EmprestimoInvalidoException();
	}

	public static boolean validarExclusaoAutor(ArrayList<Autor> lista,
			Autor autor) throws Exception {
		if ((autor != null) && (lista != null)) {
			if (lista.contains(autor)) {
				return true;
			}
			throw new AutorNaoEncontradoException();
		}
		throw new AutorInvalidoException();
	}

	public static boolean validarExclusaoEditora(ArrayList<Editora> lista,
			Editora editora) throws Exception {
		if ((editora != null) && (lista != null)) {
			if (lista.contains(editora)) {
				return true;
			}
			throw new EditoraNaoEncontradaException();
		}
		throw new EditoraInvalidaException();
	}

	public static boolean validarExclusaoObra(ArrayList<Obra> lista, Obra obra)
			throws Exception {
		if ((obra != null) && (lista != null)) {
			if (lista.contains(obra)) {
				return true;
			}
			throw new ObraNaoEncontradaException();
		}
		throw new ObraInvalidaException();
	}

	public static boolean validarExclusaoTipo(ArrayList<Tipo> lista, Tipo tipo)
			throws Exception {
		if ((tipo != null) && (lista != null)) {
			if (lista.contains(tipo)) {
				return true;
			}
			throw new TipoNaoEncontradoException();
		}
		throw new TipoInvalidoException();
	}

	public static boolean validarExclusaoUsuario(ArrayList<Usuario> lista,
			Usuario usuario) throws Exception {
		if ((usuario != null) && (lista != null)) {
			if (lista.contains(usuario)) {
				return true;
			}
			throw new UsuarioNaoEncontradoException();
		}
		throw new UsuarioInvalidoException();
	}

	public static boolean validarBiblioteca(Biblioteca biblioteca)
			throws Exception {
		if (biblioteca != null) {
			return true;
		}
		throw new ModuloInvalidoException();
	}

	// METODOS ADICIONAIS/AUXILIARES

	private static boolean possuiEspecial(String s) {
		if (s != null) {
			char[] caracteres = { ' ', ',', ':', '(', ')', '�', '|', '\\', '�',
					'/', '!', '#', '$', '%', '�', '&', '*', '+', '{', '}', '[',
					']', ';', '<', '>', '?', '"', '\'', '|', '=', '�', '�',
					'�', '�', '�', '�', '�', '�', '`', '~', '^' };
			for (int i = 0; i < caracteres.length; i++) {
				if (s.indexOf(caracteres[i]) != -1) {
					return true;
				}
			}
			if (possuiAcento(s)) {
				return true;
			}
		}
		return false;
	}

	private static boolean possuiEspecialFull(String s) {
		if (s != null) {
			char[] caracteres = { '.', '@', ' ', ',', ':', '(', ')', '�', '|',
					'\\', '�', '/', '!', '#', '$', '%', '�', '&', '*', '+',
					'{', '}', '[', ']', ';', '<', '>', '?', '"', '\'', '|',
					'=', '�', '�', '�', '�', '�', '�', '�', '�', '`', '~', '^' };
			for (int i = 0; i < caracteres.length; i++) {
				if (s.indexOf(caracteres[i]) != -1) {
					return true;
				}
			}
			if (possuiAcento(s)) {
				return true;
			}
		}
		return false;
	}

	private static boolean possuiAcento(String s) {
		String temp = s;
		temp = Normalizer.normalize(temp, Normalizer.Form.NFD);
		temp = temp.replaceAll("[^\\p{ASCII}]", "");
		if (!temp.equals(s)) {
			return true;
		}
		return false;
	}

	private static boolean possuiNumerico(String s) {
		if (s != null) {
			char[] caracteres = { '1', '2', '3', '4', '5', '6', '7', '8', '9',
					'0' };
			for (int i = 0; i < caracteres.length; i++) {
				if (s.indexOf(caracteres[i]) != -1) {
					return true;
				}
			}
		}
		return false;
	}

	private static boolean possuiMinuscula(String s) {
		if (s != null) {
			char[] caracteres = { 'q', 'w', 'e', 'r', 't', 'y', 'u', 'i', 'o',
					'p', 'a', 's', 'd', 'f', 'g', 'h', 'j', 'k', 'l', '�', 'z',
					'x', 'c', 'v', 'b', 'n', 'm' };
			for (int i = 0; i < caracteres.length; i++) {
				if (s.indexOf(caracteres[i]) != -1) {
					return true;
				}
			}
		}
		return false;
	}

	private static boolean possuiMaiuscula(String s) {
		if (s != null) {
			char[] caracteres = { 'Q', 'W', 'E', 'R', 'T', 'Y', 'U', 'I', 'O',
					'P', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L', '�', 'Z',
					'X', 'C', 'V', 'B', 'N', 'M' };
			for (int i = 0; i < caracteres.length; i++) {
				if (s.indexOf(caracteres[i]) != -1) {
					return true;
				}
			}
		}
		return false;
	}

	public static String refreshCpf(String cpf) {
		String temp = cpf + "";
		if (temp.length() == 14) {
			if ((temp.charAt(3) == '.') && (temp.charAt(7) == '.')
					&& (temp.charAt(11) == '-')) {
				String temp2 = temp.substring(0, 3) + temp.substring(4, 7)
						+ temp.substring(8, 11) + temp.substring(12, 14);
				return temp2;
			}
		}
		return cpf;
	}

	public static boolean validarNomeInstituicao(String nome) throws Exception {
		if (nome != null) {
			if(nome.equals("")) {
				return true;
			}
			String temp = nome.trim();
			if (temp.length() > 2) {
				return true;
			}
		}
		throw new NomeInstituicaoInvalidoException();
	}
}
