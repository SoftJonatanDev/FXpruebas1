
package grupo2.fxpruebas1;

import clases.UsuarioManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import java.io.IOException;



public class ViewRegistroController {
    
    
    @FXML private TextField txtUsuario;

    @FXML private TextField  txtContrasena;

    @FXML private Button btnRegistrar;

    @FXML private Button btnVolver;
    
    @FXML
    private void registrarUsuario() {
        String nombreUsuario = txtUsuario.getText();
        String contrasena = txtContrasena.getText();

        if (nombreUsuario.isEmpty() || contrasena.isEmpty()) {
            mostrarAlerta("Error", "Debe ingresar un usuario y una contraseña");
            return;
        }

        UsuarioManager.registrar(nombreUsuario, contrasena);
        mostrarAlerta("Registro exitoso", "Usuario registrado correctamente");

        txtUsuario.clear();
        txtContrasena.clear();
    }
    
    @FXML
    private void volverLogin(ActionEvent event) {
        try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/grupo2/fxpruebas1/ViewLogin.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();
    } catch (IOException e) {
        e.printStackTrace();
        mostrarAlerta("Error", "No se pudo cargar la ventana de login");
    }
    }
    
    private void limpiarCampos() {
        txtUsuario.clear();
        txtContrasena.clear();
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    
  
}
    

