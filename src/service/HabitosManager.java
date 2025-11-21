package service;

import dominio.*;

public class HabitosManager {
	private Repositorio<Usuario> usuarios;
	
	public HabitosManager(Repositorio<Usuario> usuarios) {
		super();
		this.usuarios = usuarios;
	}
	
	public void adicionarHabito(Usuario usuario, Habito habito) throws HabitosException {
		if(!(usuario == null || habito == null)) {		
			int LIMITE = 5;	
			if(!(usuario.getHabitos().size() >= LIMITE)) {				
				usuario.getHabitos().add(habito);
			}else {
				throw new HabitosException("Limite de hábitos ultrapassado!");
			}
		}else {
			throw new HabitosException("Usuario ou habito nulo!");
		}
	}
	
	public void cumprirObjetivo(Usuario usuario, Habito habito) throws HabitosException{
		if(!(usuario == null || habito == null)) {
			if(usuario.getHabitos().contains(habito)) {
				
				Habito real = usuario.getHabitos().get(usuario.getHabitos().indexOf(habito));
				real.setQntDiasFeitos(real.getQntDiasFeitos() + 1);
				if (real.getQntDiasFeitos() >= real.getMetaDias()) {
	                usuario.getHabitos().remove(real);
	                usuario.setHabitosConcluidos(
	                    usuario.getHabitosConcluidos() + 1
	                );
	            }
;				
			}else {
				throw new HabitosException("Habito não associado ao usuario!");
			}
		}else {
			throw new HabitosException("Usuario ou habito nulo!");
		}
	}

	public void mostrarProgresso() {
		
	}
	
	
	public Repositorio<Usuario> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(Repositorio<Usuario> usuarios) {
		this.usuarios = usuarios;
	}
}
