package dao;

import java.util.List;

import entities.Usuario;

public interface UsuarioDAO {
	
	void insert(Usuario obj);
	void update(Usuario obj);
	void deleteById(Integer id);
	boolean selecionar(Usuario obj);
	Usuario findById(Integer id);
	List<Usuario> findAll();
}
