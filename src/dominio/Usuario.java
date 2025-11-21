package dominio;

public class Usuario {
	private String nome;
	private Repositorio<Habito> habitos;
	private int habitosConcluidos;
	
	public Usuario(String nome, Repositorio<Habito> habitos, int habitosConcluidos) {
		super();
		this.nome = nome;
		this.habitos = habitos;
		this.habitosConcluidos = habitosConcluidos;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Repositorio<Habito> getHabitos() {
		return habitos;
	}
	public void setHabitos(Repositorio<Habito> habitos) {
		this.habitos = habitos;
	}
	public int getHabitosConcluidos() {
		return habitosConcluidos;
	}
	public void setHabitosConcluidos(int habitosConcluidos) {
		this.habitosConcluidos = habitosConcluidos;
	}
}
