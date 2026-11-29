package extra;

public abstract class Excecao {

	private static final long serialVersionUID = 1L;

	public long getSerialVersionUID() {
		return serialVersionUID;
	}

	// ---------------------------------------

	public static class NomeInvalidoException extends Exception {
		public NomeInvalidoException() {
			super("O nome nao parece valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class LocalizacaoInvalidaException extends Exception {
		public LocalizacaoInvalidaException() {
			super("Ha um problema com essa localizacao!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class AutorInvalidoException extends Exception {
		public AutorInvalidoException() {
			super("Hove um problema com este autor!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class AnoInvalidoException extends Exception {
		public AnoInvalidoException() {
			super("Este ano nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EditoraInvalidaException extends Exception {
		public EditoraInvalidaException() {
			super("Hove um problema com esta editora!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class NSerieInvalidoException extends Exception {
		public NSerieInvalidoException() {
			super("O ISBN/ISSN nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class CodObraInvalidoException extends Exception {
		public CodObraInvalidoException() {
			super("O codigo da obra nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class TipoInvalidoException extends Exception {
		public TipoInvalidoException() {
			super("Hove um problema com este tipo de obra!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ComentarioInvalidoException extends Exception {
		public ComentarioInvalidoException() {
			super("Hove um problema com o comentario!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EmprestimoInvalidoException extends Exception {
		public EmprestimoInvalidoException() {
			super("Essa obra nao esta disponivel para emprestimo!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EmprestimoNaoConcluidoException extends Exception {
		public EmprestimoNaoConcluidoException() {
			super("Problemas ao realizar o emprestimo!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EmprestimosNaoAtivosException extends Exception {
		public EmprestimosNaoAtivosException() {
			super("Este usuario nao possui emprestimos ativos!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EmprestimoAtivoNaoEncontradoException extends Exception {
		public EmprestimoAtivoNaoEncontradoException() {
			super("Nenhum emprestimo ativo encontrado!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class DevolucaoInvalidaException extends Exception {
		public DevolucaoInvalidaException() {
			super("Hove um problema ao realizar a devolucao desta obra!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class MatriculaInvalidaException extends Exception {
		public MatriculaInvalidaException() {
			super("Este numero de matricula nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class TelefoneInvalidoException extends Exception {
		public TelefoneInvalidoException() {
			super("Este numero de telefone nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EmailInvalidoException extends Exception {
		public EmailInvalidoException() {
			super("Este e-mail nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class CpfInvalidoException extends Exception {
		public CpfInvalidoException() {
			super("Este CPF nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ObraInvalidaException extends Exception {
		public ObraInvalidaException() {
			super("Houve um problema com esta obra!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class PrazoInvalidoException extends Exception {
		public PrazoInvalidoException() {
			super("O prazo para devolucao nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class QuantidadeMaximaInvalidaException extends Exception {
		public QuantidadeMaximaInvalidaException() {
			super("A quantidade maxima de obras nao e valida!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ExcessoDeObrasException extends Exception {
		public ExcessoDeObrasException() {
			super("Numero maximo de obras atingido!");
		}

		private static final long serialVersionUID = 1L;
	}

	// ------

	public static class AutorExistenteException extends Exception {
		public AutorExistenteException() {
			super("O autor que voce esta tentando adicionar ja existe!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EditoraExistenteException extends Exception {
		public EditoraExistenteException() {
			super("A editora que voce esta tentando adicionar ja existe!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ObraExistenteException extends Exception {
		public ObraExistenteException() {
			super("A obra que voce esta tentando adicionar ja existe!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class TipoExistenteException extends Exception {
		public TipoExistenteException() {
			super("O tipo que voce esta tentando adicionar ja existe!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class AutorNaoEncontradoException extends Exception {
		public AutorNaoEncontradoException() {
			super("Nenhum autor encontrado!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EditoraNaoEncontradaException extends Exception {
		public EditoraNaoEncontradaException() {
			super("Nenhuma editora encontrada!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ObraNaoEncontradaException extends Exception {
		public ObraNaoEncontradaException() {
			super("Nenhuma obra encontrada!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class TipoNaoEncontradoException extends Exception {
		public TipoNaoEncontradoException() {
			super("Nenhum tipo de obra encontrado!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class LoginInvalidoException extends Exception {
		public LoginInvalidoException() {
			super("Este login nao e valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ObraNaoEmprestadaException extends Exception {
		public ObraNaoEmprestadaException() {
			super("Esta obra nao esta em posse deste usuario!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class SenhaInvalidaException extends Exception {
		public SenhaInvalidaException() {
			super("Esta senha nao e valida!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class SenhasDiferentesException extends Exception {
		public SenhasDiferentesException() {
			super("As senhas nao estao iguais!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class SenhaErradaException extends Exception {
		public SenhaErradaException() {
			super("As senha esta errada!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ObraNaoDisponivelException extends Exception {
		public ObraNaoDisponivelException() {
			super("Esta obra nao esta disponivel para emprestimo!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ContaBloqueadaException extends Exception {
		public ContaBloqueadaException() {
			super(
					"Esta conta foi bloqueada por erros repetitivos da senha! Procure o administrador!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ContaNaoBloqueadaException extends Exception {
		public ContaNaoBloqueadaException() {
			super(
					"Impossivel redefinir a senha! Esta conta nao esta bloqueada!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class UsuarioExistenteException extends Exception {
		public UsuarioExistenteException() {
			super("Este usuario ja existe!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class UsuarioInvalidoException extends Exception {
		public UsuarioInvalidoException() {
			super("Hove um problema com este usuario!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class UsuarioNaoEncontradoException extends Exception {
		public UsuarioNaoEncontradoException() {
			super("Este usuario nao foi encontrado!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ExcluirUsuarioLogadoException extends Exception {
		public ExcluirUsuarioLogadoException() {
			super("Voce nao pode excluir a conta em que esta logado!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class LoginSenhaInvalidosException extends Exception {
		public LoginSenhaInvalidosException() {
			super("Forneca um login e uma senha!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ModuloInvalidoException extends Exception {
		public ModuloInvalidoException() {
			super("Houve um problema nos modulos da biblioteca!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class DescricaoInvalidaException extends Exception {
		public DescricaoInvalidaException() {
			super("Esta descricao nao e valida!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class TituloInvalidoException extends Exception {
		public TituloInvalidoException() {
			super("O titulo nao parece valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EdicaoInvalidaException extends Exception {
		public EdicaoInvalidaException() {
			super("A edicao nao parece valida!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class VolumeInvalidoException extends Exception {
		public VolumeInvalidoException() {
			super("O volume nao parece valido!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class QuantidadeInvalidaException extends Exception {
		public QuantidadeInvalidaException() {
			super("A quantidade nao parece valida!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class TextoInvalidoConsultaException extends Exception {
		public TextoInvalidoConsultaException() {
			super("O texto nao parece valido para esta consulta!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class LoginIndisponivelException extends Exception {
		public LoginIndisponivelException() {
			super("Este login nao esta disponivel!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class CpfCadastradoException extends Exception {
		public CpfCadastradoException() {
			super("Este CPF ja esta cadastrado!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ExcluirAdminException extends Exception {
		public ExcluirAdminException() {
			super("Nao e possivel excluir a conta principal de administrador!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class LogoffInvalidoException extends Exception {
		public LogoffInvalidoException() {
			super("Nenhum usuario logado!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ObraEmPosseException extends Exception {
		public ObraEmPosseException() {
			super("Esta obra ja esta em posse deste usuario!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class OperacaoAdminException extends Exception {
		public OperacaoAdminException() {
			super(
					"Nao e possivel realizar esta operacao na conta principal de administrador!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EmprestimoNaoEncontradoException extends Exception {
		public EmprestimoNaoEncontradoException() {
			super("Nenhum emrpestimo encontrado!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class AutorEditoraTipoNaoEncontradosException extends Exception {
		public AutorEditoraTipoNaoEncontradosException() {
			super("Nenhum Autor, Editora ou Tipo de obra encontrados!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class AutorUsadoException extends Exception {
		public AutorUsadoException() {
			super("Este autor esta selecionado em pelo menos uma obra!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class EditoraUsadaException extends Exception {
		public EditoraUsadaException() {
			super("Esta editora esta selecionada em pelo menos uma obra!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class TipoUsadoException extends Exception {
		public TipoUsadoException() {
			super("Este tipo de obra esta selecionado em pelo menos uma obra!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class ObraUsadaException extends Exception {
		public ObraUsadaException() {
			super("Esta obra esta selecionada em pelo menos um emprestimo ativo!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class UsuarioUsadoException extends Exception {
		public UsuarioUsadoException() {
			super("Este usuario possui pelo menos um emprestimo ativo!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class InstituicaoNaoDefinidaException extends Exception {
		public InstituicaoNaoDefinidaException() {
			super("Nenhuma instituicao definida. E necessario definir uma instituicao para definir a matricula!");
		}

		private static final long serialVersionUID = 1L;
	}

	public static class NomeInstituicaoInvalidoException extends Exception {
		public NomeInstituicaoInvalidoException() {
			super("O nome da instituicao nao parece valido!");
		}

		private static final long serialVersionUID = 1L;
	}
}
