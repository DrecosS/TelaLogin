package gui;

import java.net.URL;
import java.util.ResourceBundle;

import dao.UsuarioDAO;
import entities.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import services.UsuarioService;
import util.Constraints;

public class loginController implements Initializable{
		
		private Usuario entity;
		private UsuarioService service;
		
		
	 	@FXML 
	 	private TextField txtLogin;
	    @FXML 
	    private PasswordField txtSenha;
	    @FXML 
	    private Label lblMensagem;

	    
	    public void setEntity(Usuario entity) {
			this.entity = entity;
		}

		public void setService(UsuarioService service) {
			this.service = service;
		}

		@FXML
	    private void logar(ActionEvent event) {

	        Usuario usuario = new Usuario(
	                txtLogin.getText(),
	                txtSenha.getText()
	        );

	        UsuarioDAO dao = new UsuarioDAO();

	        if (dao.selecionar(usuario)) {
	            abrirTelaPrincipal();
	        } else {
	            lblMensagem.setText("Login ou senha inválidos!");
	        }
	    }

	    private void abrirTelaPrincipal() {
	        try {
	            Stage stage = new Stage();
	            stage.setScene(new Scene(
	                    FXMLLoader.load(getClass().getResource("/view/Principal.fxml"))
	            ));
	            stage.setTitle("Menu Principal");
	            stage.show();

	            // Fecha tela login
	            Stage atual = (Stage) txtLogin.getScene().getWindow();
	            atual.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

		@Override
		public void initialize(URL url, ResourceBundle rb) {
			initializeNodes();
			
		}
		
		private void initializeNodes() {
			Constraints.setTextFieldInteger(txtLogin);
			Constraints.setTextFieldMaxLength(txtSenha, 30);
		}
}
