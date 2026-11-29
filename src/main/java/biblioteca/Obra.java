package biblioteca;

public class Obra implements Comparable {

	public Obra(String titulo, String localizacao, Editora editora,
			Autor autor, String codObra, Tipo tipo, String quantidade)
			throws Exception {
		setTitulo(titulo);
		setLocalizacao(localizacao);
		setEditora(editora);
		setAutor(autor);
		setCodObra(codObra);
		setTipo(tipo);
		setQuantidade(quantidade);
		codigo = extra.Gerador.codeGenerator();
	}

	public static final int INCLUIR_COMENTARIOS = 0;
	public static final int SEM_COMENTARIOS = 1;

	private static int count_codigo = 1;

	private String titulo = "";
	private String localizacao = "";
	private Autor autor;
	private int ano = 0;
	private Editora editora;
	private byte edicao = 0;
	private byte volume = 0;
	private int quantidade = 1;
	private String nSerie = "";
	private String codObra = "";
	private Tipo tipo;
	private long codigo;
	private int quantEmprestada = 0;
	private int quantDisponivel = 1;
	private boolean emprestavel = true;
	private String descricao = "";
	private String comentarios = "";
	private int quantidadeTotalDeEmprestimos = 0;

	public void setTitulo(String titulo) throws Exception {
		if (extra.Validacao.validarTitulo(titulo)) {
			this.titulo = titulo.trim();
		}
	}

	public void setLocalizacao(String localizacao) throws Exception {
		if (extra.Validacao.validarLocalizacao(localizacao)) {
			this.localizacao = localizacao.trim();
		}
	}

	public void setAutor(Autor autor) throws Exception {
		if (extra.Validacao.validarAutor(autor)) {
			this.autor = autor;
		}
	}

	public void setAno(String ano) throws Exception {
		if (ano != null) {
			if (ano.length() > 0) {
				if (extra.Validacao.validarAno(ano)) {
					this.ano = Integer.parseInt(ano);
				}
			} else {
				this.ano = 0;
			}
		}
	}

	public void setEditora(Editora editora) throws Exception {
		if (extra.Validacao.validarEditora(editora)) {
			this.editora = editora;
		}
	}

	public void setEdicao(String edicao) throws Exception {
		if (edicao != null) {
			if (edicao.length() > 0) {
				if (extra.Validacao.validarEdicao(edicao)) {
					this.edicao = Byte.parseByte(edicao);
				}
			} else {
				this.edicao = 0;
			}
		}
	}

	public void setVolume(String volume) throws Exception {
		if (volume != null) {
			if (volume.length() > 0) {
				if (extra.Validacao.validarVolume(volume)) {
					this.volume = Byte.parseByte(volume);
				}
			} else {
				this.volume = 0;
			}
		}
	}

	public void setQuantidade(String quantidade) throws Exception {
		if (quantidade != null) {
			if (extra.Validacao.validarQuantidade(quantidade)) {
				this.quantidade = Integer.parseInt(quantidade);
				atualizarDisponivel();
			}
		}
	}

	public void setNSerie(String nSerie) throws Exception {
		if (extra.Validacao.validarNSerie(nSerie)) {
			this.nSerie = nSerie;
		}
	}

	public void setCodObra(String codObra) throws Exception {
		if (extra.Validacao.validarCodObra(codObra)) {
			this.codObra = codObra;
		}
	}

	public void setTipo(Tipo tipo) throws Exception {
		if (extra.Validacao.validarTipo(tipo)) {
			this.tipo = tipo;
		}
	}

	public void setComentarios(String comentarios) throws Exception {
		if (extra.Validacao.validarComentario(comentarios)) {
			this.comentarios = comentarios;
		}
	}

	public void setEmprestavel(boolean emprestavel) throws Exception {
		this.emprestavel = emprestavel;
	}

	public void setDescricao(String descricao) throws Exception {
		if (extra.Validacao.validarDescricao(descricao)) {
			this.descricao = descricao;
		}
	}

	public String getTitulo() {
		return this.titulo;
	}

	public String getLocalizacao() {
		return localizacao;
	}

	public Autor getAutor() {
		return autor;
	}

	public String getAno() {
		if (ano == 0) {
			return "";
		} else {
			return "" + ano;
		}
	}

	public Editora getEditora() {
		return editora;
	}

	public String getEdicao() {
		if (edicao == 0) {
			return "";
		} else {
			return "" + edicao;
		}
	}

	public String getVolume() {
		if (volume == 0) {
			return "";
		} else {
			return "" + volume;
		}
	}

	public String getQuantidade() {
		return "" + quantidade;
	}

	public String getNSerie() {
		return nSerie;
	}

	public String getCodObra() {
		return codObra;
	}

	public Tipo getTipo() {
		return tipo;
	}

	public long getCodigo() {
		return codigo;
	}

	public int getQuantEmprestada() {
		return quantEmprestada;
	}

	public int getQuantDisponivel() {
		return quantDisponivel;
	}

	public String getComentarios() {
		return comentarios;
	}

	public String getDescricao() {
		return descricao;
	}

	public String getInformacoes(int indice) {
		String emprestavel;
		if (this.emprestavel) {
			emprestavel = "Sim";
		} else {
			emprestavel = "Nao";
		}
		String temp = "CODIGO: " + codigo + "\n" + "TITULO: " + titulo + "\n\n"
				+ "DESCRICAO:\n" + descricao + "\n\n" + "AUTOR: "
				+ autor.getAbrName() + "\n" + "EDITORA: " + editora.getNome()
				+ "\n" + "ANO: " + getAno() + "\n" + "EDICAO: " + getEdicao()
				+ "\n" + "VOLUME: " + getVolume() + "\n" + "ISBN/ISSN: "
				+ nSerie + "\n\n" + "TIPO: " + tipo.getNome() + "\n"
				+ "LOCALIZACAO: " + localizacao + "\n" + "CODIGO DA OBRA: "
				+ codObra + "\n\n" + "DISPONIVEL PARA EMPRESTIMO: "
				+ emprestavel;
		if (this.emprestavel) {
			temp += "\nQUANTIDADE DE EMPRESTIMOS: "
					+ quantidadeTotalDeEmprestimos + "\n"
					+ "QUANTIDADE EMPRESTADA: " + quantEmprestada + "\n"
					+ "QUANTIDADE DISPONIVEL: " + quantDisponivel + "\n"
					+ "QUANTIDADE TOTAL: " + quantidade;
		}
		if(indice == INCLUIR_COMENTARIOS) {
			temp += "\n\nCOMENTARIOS:\n" + comentarios;
		}
		return temp;
	}

	public boolean emprestavel() {
		return emprestavel;
	}

	private void atualizarDisponivel() {
		quantDisponivel = quantidade - quantEmprestada;
	}

	public boolean emprestar() throws Exception {
		if (extra.Validacao.validarEmprestimo(quantDisponivel, emprestavel)) {
			quantEmprestada++;
			quantidadeTotalDeEmprestimos++;
			atualizarDisponivel();
			return true;
		}
		return false;
	}

	public void devolver() throws Exception {
		if (extra.Validacao.validarDevolucao(quantEmprestada)) {
			quantEmprestada--;
			atualizarDisponivel();
		}
	}

	public int compareTo(Object arg0) {
		if (arg0 instanceof Obra) {
			Obra temp = (Obra) arg0;
			return titulo.compareTo(temp.getTitulo());
		}
		return 0;
	}
}
