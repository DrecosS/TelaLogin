package impl;

import dao.UsuarioDAO;
import db.DB;

public class DaoFactory {
	
	public static UsuarioDAO createUsuarioDao() {
		return new UsuarioDaoJDBC(DB.getConnection());
	}
	
}
