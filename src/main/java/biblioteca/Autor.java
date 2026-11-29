package biblioteca;

public class Autor implements Comparable {

	public Autor(String fullName, String abrName) throws Exception {
		setFullName(fullName);
		setAbrName(abrName);
		codigo = extra.Gerador.codeGenerator();
	}

	public static final int INCLUIR_COMENTARIOS = 0;
	public static final int SEM_COMENTARIOS = 1;

	private static int count_codigo = 1;

	private String fullName = "";
	private String abrName = "";
	private long codigo;
	private String comentarios = "";

	public void setFullName(String nome) throws Exception {
		if (extra.Validacao.validarNome(nome)) {
			fullName = nome.trim();
		}
	}

	public void setAbrName(String nome) throws Exception {
		if (extra.Validacao.validarNome(nome)) {
			abrName = nome.trim();
		}
	}

	public void setComentarios(String comentarios) throws Exception {
		if(extra.Validacao.validarComentario(comentarios)) {
			this.comentarios = comentarios;
		}
	}

	public String getFullName() {
		return fullName;
	}

	public String getAbrName() {
		return abrName;
	}

	public long getCodigo() {
		return codigo;
	}

	public String getComentarios() {
		return comentarios;
	}

	public String getInformacoes(int indice) {
		String temp =  "CODIGO: " + codigo + "\n" +
				"NOME DO AUTOR: " + fullName + "\n" +
				"NOME COMUM: " + abrName;
		if(indice == INCLUIR_COMENTARIOS) {
			temp += "\n\nCOMENTARIOS:\n" +
					comentarios;
		}
		return temp;
	}

	public int compareTo(Object arg0) {
		if (arg0 instanceof Autor) {
			Autor temp = (Autor) arg0;
			return abrName.compareTo(temp.getAbrName());
		}
		return 0;
	}

}
