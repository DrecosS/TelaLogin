package services;

import java.util.List;

import dao.UsuarioDAO;
import entities.Usuario;
import impl.DaoFactory;

public class UsuarioService {
	
	private UsuarioDAO dao = DaoFactory.createUsuarioDao();
	
	public List<Usuario> findAll(){
		return dao.findAll();
	}
	
	public void saveOrUpdate(Usuario obj) {
		if (obj.getId() == null) {
			dao.insert(obj);
		}
		else {
			dao.update(obj);
		}
	}
	
	public void remove(Usuario obj) {
		dao.deleteById(obj.getId());
	}
}
