package biblioteca;

import java.util.ArrayList;
import java.util.Calendar;

import pessoas.Usuario;
import extra.Excecao.*;

public class Emprestimo implements Comparable {

	public Emprestimo(int prazo, int quant_maxima, Usuario usuario)
			throws Exception {
		atualizarDataDeEmprestimo();
		setPrazo(prazo);
		setQuantidadeMaxima(quant_maxima);
		ativo = false;
		obras = new ArrayList<ObraEmprestada>();
		setUsuario(usuario);
		codigo = extra.Gerador.codeGenerator();
	}

	// ----------------------------------------
	public class ObraEmprestada {
		public ObraEmprestada(Obra obra) {
			this.obra = obra;
			devolvido = false;
		}

		private Obra obra;
		private boolean devolvido;
		private Calendar dataDevolvido;
		private int atrazo = 0;
		private int tempoDeEmprestimo = 0;

		public void devolver() {
			devolvido = true;
			dataDevolvido = Calendar.getInstance();
		}

		public Obra getObra() {
			return obra;
		}

		public boolean devolvido() {
			return devolvido;
		}

		public Calendar getDataDevolvido() {
			return dataDevolvido;
		}

		public int getAtrazo() {
			atualizarAtrazo();
			return atrazo;
		}

		public long getAtrazoDevolvido() {
			atualizarAtrazoDevolvido();
			return atrazo;
		}

		public int getTempoDeEmprestimo() {
			atualizarTempoDeEmprestimo();
			return tempoDeEmprestimo;
		}

		public int getTempoDeEmprestimoDevolvido() {
			atualizarTempoDeEmprestimoDevolvido();
			return tempoDeEmprestimo;
		}

		public String getInformacoes() {
			String temp = "- " + obra.getCodigo() + " - " + obra.getTitulo()
					+ "\n";
                        if (devolvido) {
				temp += "   Devolvida em: " + getData(dataDevolvido) + "\n"
						+ "   Atrazo: " + getAtrazoDevolvido() + " dia(s)\n"
						+ "   Tempo do emprestimo: "
						+ getTempoDeEmprestimoDevolvido() + " dia(s)";
			} else {
				temp += "   Atrazo: " + getAtrazo() + " dia(s)\n"
						+ "   Tempo do emprestimo: " + getTempoDeEmprestimo()
						+ " dia(s)";
			}
			return temp;
		}

		private void atualizarAtrazo() {
			Calendar temp = Calendar.getInstance();
			int MILLIS_IN_DAY = 86400000;
			atrazo = (int) ((temp.getTimeInMillis() - dataDeDevolucao
					.getTimeInMillis()) / MILLIS_IN_DAY);
			if (atrazo < 0) {
				atrazo = 0;
			}
		}

		private void atualizarAtrazoDevolvido() {
			int MILLIS_IN_DAY = 86400000;
			atrazo = (int) ((dataDevolvido.getTimeInMillis() - dataDeDevolucao
					.getTimeInMillis()) / MILLIS_IN_DAY);
			if (atrazo < 0) {
				atrazo = 0;
			}
		}

		private void atualizarTempoDeEmprestimo() {
			Calendar temp = Calendar.getInstance();
			int MILLIS_IN_DAY = 86400000;
			tempoDeEmprestimo = (int) ((temp.getTimeInMillis() - dataDeEmprestimo
					.getTimeInMillis()) / MILLIS_IN_DAY);
		}

		private void atualizarTempoDeEmprestimoDevolvido() {
			int MILLIS_IN_DAY = 86400000;
			tempoDeEmprestimo = (int) ((dataDevolvido.getTimeInMillis() - dataDeEmprestimo
					.getTimeInMillis()) / MILLIS_IN_DAY);
		}

		public boolean atrasado() {
			atualizarAtrazo();
			return atrazo > 0;
		}
	}

	// ----------------------------------------

	public static final int INCLUIR_COMENTARIOS = 0;
	public static final int SEM_COMENTARIOS = 1;

	private static int count_codigo = 1;

	private int quant_maxima;
	private int prazo;
	private ArrayList<ObraEmprestada> obras;
	private Calendar dataDeEmprestimo;
	private Calendar dataDeDevolucao;
	private boolean ativo;
	private Usuario usuario;
	private long codigo;
	private boolean realizado = false;

	public void setPrazo(int prazo) throws Exception {
		if (extra.Validacao.validarPrazo(prazo)) {
			this.prazo = prazo;
			atualizarDataDeDevolucao();
		}
	}

	public void setQuantidadeMaxima(int quant_maxima) throws Exception {
		if (extra.Validacao.validarQuantidadeMaxima(quant_maxima)) {
			this.quant_maxima = quant_maxima;
		}
	}

	public void addObra(Obra obra) throws Exception {
		ObraEmprestada obrae = new ObraEmprestada(obra);
		if ((extra.Validacao.validarObra(obras, obrae))
				&& (extra.Validacao.validarObra(obras, quant_maxima))) {
			if (!usuario.getObrasEmPosse().contains(obra)) {
				obras.add(obrae);
				return;
			}
			throw new ObraEmPosseException();
		}
	}

	public void removerObra(Obra obra) throws Exception {
		if (extra.Validacao.validarExclusaoObra(getObras(), obra)) {
			for (ObraEmprestada temp : obras) {
				if (temp.getObra().equals(obra)) {
					obras.remove(temp);
					return;
				}
			}
			throw new ObraNaoEncontradaException();
		}
	}

	public boolean devolver(int codigo) throws Exception {
		for (ObraEmprestada temp : obras) {
			if (codigo == temp.getObra().getCodigo()) {
				if (!temp.devolvido()) {
					temp.devolver();
					temp.getObra().devolver();
					atualizarStatus();
					return true;
				}
				throw new ObraNaoEncontradaException();
			}
		}
		throw new ObraNaoEncontradaException();
	}

	public boolean devolver(Obra obra) throws Exception {
		if (extra.Validacao.validarObra(obra)) {
			for (ObraEmprestada temp : obras) {
				if (temp.getObra().equals(obra)) {
					if (!temp.devolvido()) {
						temp.devolver();
						temp.getObra().devolver();
						atualizarStatus();
						return true;
					}
					throw new ObraNaoEncontradaException();
				}
			}
		}
		throw new ObraNaoEncontradaException();
	}

	public int getPrazo() {
		return prazo;
	}

	public int getQuantidadeDeObras() {
		return obras.size();
	}

	public Calendar getDataDeEmprestimo() {
		return dataDeEmprestimo;
	}

	public Calendar getDataDeDevolucao() {
		return dataDeDevolucao;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public long getCodigo() {
		return codigo;
	}

	public String getInformacoes() {
		String nomeUsuario;
		if (usuario != null) {
			nomeUsuario = usuario.getCodigo() + " - " + usuario.getNome();
		} else {
			nomeUsuario = "Usuario excluido!";
		}
		String obrasNoEmprestimo = "";
		for (ObraEmprestada temp : obras) {
			if (realizado) {
				obrasNoEmprestimo += temp.getInformacoes() + "\n";
			} else {
				obrasNoEmprestimo = "- " + temp.getObra().getCodigo() + " - "
						+ temp.getObra().getTitulo() + "\n";
			}
		}
		String temp = "";
		if (getQuantidadeDeObras() == 0) {
			temp += "ATENCAO!\n" + "ADICIONE PELO MENOS UMA OBRA!\n\n";
		}
		return temp + "CODIGO: " + codigo + "\n" + "QUANTIDADE DE OBRAS: "
				+ getQuantidadeDeObras() + "\n\n" + "USUARIO: " + nomeUsuario
				+ "\n\n" + "OBRAS NO EMPRESTIMO:\n" + obrasNoEmprestimo + "\n"
				+ "PRAZO: " + prazo + " dia(s)\n\n" + "DATA DO EMPRESTIMO: "
				+ getData(dataDeEmprestimo) + "\n" + "DEVOLUCAO PREVISTA: "
				+ getData(dataDeDevolucao);
	}

	public ArrayList<Obra> getObras() {
		ArrayList<Obra> temp = new ArrayList<Obra>();
		for (ObraEmprestada temp2 : obras) {
			if (temp2.getObra() == null) {
				obras.remove(temp2);
			}
			temp.add(temp2.getObra());
		}
		return temp;
	}

	public ArrayList<ObraEmprestada> getObrasFull() {
		return obras;
	}

	public ArrayList<Obra> getObrasNaoDevolvidas() {
		ArrayList<Obra> temp = new ArrayList<Obra>();
		for (ObraEmprestada temp2 : obras) {
			if (temp2.getObra() == null) {
				obras.remove(temp2);
			}
			if (!temp2.devolvido()) {
				temp.add(temp2.getObra());
			}
		}
		return temp;
	}

	public ArrayList<Obra> getObrasAtrasadas() {
		ArrayList<Obra> temp = new ArrayList<Obra>();
		for (ObraEmprestada temp2 : obras) {
			if (temp2.getObra() == null) {
				obras.remove(temp2);
			}
			if (temp2.atrasado()) {
				temp.add(temp2.getObra());
			}
		}
		return temp;
	}

	public boolean ativo() {
		return ativo;
	}

	public boolean emDia() {
		for (ObraEmprestada temp : obras) {
			temp.atualizarAtrazo();
			if (temp.getAtrazo() > 0) {
				return false;
			}
		}
		return true;
	}

	public void realizarEmprestimo() throws Exception {
		if (extra.Validacao.validarEmprestimo(this)) {
			atualizarDataDeEmprestimo();
			atualizarDataDeDevolucao();
			ativo = true;
			realizado = true;
			codigo = count_codigo++;
		}
	}

	private void atualizarDataDeEmprestimo() {
		dataDeEmprestimo = Calendar.getInstance();
	}

	private void atualizarDataDeDevolucao() {
		dataDeDevolucao = (Calendar) dataDeEmprestimo.clone();
		dataDeDevolucao.add(Calendar.DATE, prazo);
	}

	private void setUsuario(Usuario usuario) throws Exception {
		if (extra.Validacao.validarUsuario(usuario)) {
			this.usuario = usuario;
		}
	}

	private void atualizarStatus() {
		for (ObraEmprestada temp : obras) {
			if (!temp.devolvido()) {
				return;
			}
		}
		ativo = false;
	}

	public int compareTo(Object arg0) {
		if (arg0 instanceof Emprestimo) {
			Emprestimo temp = (Emprestimo) arg0;
			return dataDeEmprestimo.compareTo(temp.getDataDeDevolucao());
		}
		return 0;
	}

	public String getData(Calendar data) {
		if (data != null) {
			return data.get(Calendar.DATE) + "/"
					+ (data.get(Calendar.MONTH) + 1) + "/"
					+ data.get(Calendar.YEAR);
		} else {
			return "";
		}
	}

	protected void excluirUsuario() {
		usuario = null;
	}
}
