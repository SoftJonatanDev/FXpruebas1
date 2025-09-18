
package grupo2.fxpruebas1;

import clases.Usuario;
import clases.UsuarioManager;
import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class ViewLoginController{


    @FXML
    private TextField txtUsuario;

    @FXML
    private TextField txtContrasena;

    @FXML
    private Button btnRegistrar;

    @FXML
    private Button btnVolver;

    // Método para registrar un usuario
    @FXML
    private void ingresar(ActionEvent event) {
        String nombreUsuario = txtUsuario.getText();
        String contrasena = txtContrasena.getText();

        if (nombreUsuario.isEmpty() || contrasena.isEmpty()) {
            mostrarAlerta("Error", "Debe ingresar un usuario y una contraseña");
            return;
        }

    // Aquí va la validación, no el registro
        if (UsuarioManager.validarLogin(nombreUsuario, contrasena)) {
                mostrarAlerta("Login exitoso", "Bienvenido " + nombreUsuario);
        // Aquí puedes abrir la ventana principal
        } else {
            mostrarAlerta("Error", "Usuario o contraseña incorrectos");
        }

        txtUsuario.clear();
        txtContrasena.clear();
    }

    // Método para volver al login
    @FXML
    private void abrirRegistro(ActionEvent event) {
        System.out.println("Botón REGISTRARSE presionado");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/grupo2/fxpruebas1/ViewRegistro.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Registro de Usuario");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarAlerta("Error", "No se pudo cargar la ventana de registro");
        }
    }

    // Método para mostrar alertas
    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    
}
