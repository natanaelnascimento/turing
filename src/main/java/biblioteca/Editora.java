package biblioteca;

public class Editora implements Comparable {

	public Editora(String nome) throws Exception {
		setNome(nome);
		codigo = extra.Gerador.codeGenerator();
	}

	public static final int INCLUIR_COMENTARIOS = 0;
	public static final int SEM_COMENTARIOS = 1;

	private static int count_codigo = 1;

	private String nome = "";
	private long codigo;
	private String comentarios = "";

	public void setNome(String nome) throws Exception {
		if(extra.Validacao.validarNomeGer(nome)) {
			this.nome = nome.trim();
		}
	}

	public void setComentarios(String comentarios) throws Exception {
		if(extra.Validacao.validarComentario(comentarios)) {
			this.comentarios = comentarios;
		}
	}

	public String getNome() {
		return nome;
	}

	public long getCodigo() {
		return codigo;
	}

	public String getComentarios() {
		return comentarios;
	}

	public String getInformacoes(int indice) {
		String temp = "CODIGO: " + codigo + "\n" +
				"NOME: " + nome;
		if(indice == INCLUIR_COMENTARIOS) {
			temp += "\n\nCOMENTARIOS:\n" +
					comentarios;
		}
		return temp;
	}

	public int compareTo(Object arg0) {
		if (arg0 instanceof Editora) {
			Editora temp = (Editora) arg0;
			return nome.compareTo(temp.getNome());
		}
		return 0;
	}
}
