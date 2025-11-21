package dominio;

public class Habito {
	private String nome;
	private String descricao;
	private int qntDiasFeitos;
	private int metaDias;
	
	public Habito(String nome, String descricao, int qntDiasFeitos, int metaDias) {
		super();
		this.nome = nome;
		this.descricao = descricao;
		this.qntDiasFeitos = qntDiasFeitos;
		this.metaDias = metaDias;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public int getQntDiasFeitos() {
		return qntDiasFeitos;
	}
	public void setQntDiasFeitos(int qntDiasFeitos) {
		this.qntDiasFeitos = qntDiasFeitos;
	}
	public int getMetaDias() {
		return metaDias;
	}
	public void setMetaDias(int metaDias) {
		this.metaDias = metaDias;
	}
}
