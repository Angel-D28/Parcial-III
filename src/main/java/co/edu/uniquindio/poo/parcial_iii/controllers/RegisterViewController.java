package co.edu.uniquindio.poo.parcial_iii.controllers;

import co.edu.uniquindio.poo.parcial_iii.Model.Clinica;
import co.edu.uniquindio.poo.parcial_iii.Model.DataBase;
import co.edu.uniquindio.poo.parcial_iii.Model.Paciente;
import co.edu.uniquindio.poo.parcial_iii.Model.Utils.Utils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;

public class RegisterViewController {

    @FXML
    private Button btnRegisterClient;

    @FXML
    private Hyperlink hyperLLogin;

    @FXML
    private BorderPane rootPane;

    @FXML
    private TextField txtEmailClient;

    @FXML
    private TextField txtIdClient;

    @FXML
    private TextField txtName;

    @FXML
    private PasswordField txtPasswordClient;

    @FXML
    private TextField txtPhoneNumberClient;

    @FXML
    private TextField txtUserNameClient;

    @FXML
    void goToLogin(ActionEvent event) {
        Utils.replaceScene(event, "loginView.fxml", "Login");
    }

    @FXML
    void register(ActionEvent event) {
        String id = txtIdClient.getText();
        String nombre = txtName.getText();
        String email = txtEmailClient.getText();
        String telefono = txtPhoneNumberClient.getText();
        String usuario = txtUserNameClient.getText();
        String contrasenia = txtPasswordClient.getText();

        if (id.isEmpty() || nombre.isEmpty() || email.isEmpty() || telefono.isEmpty() || usuario.isEmpty() || contrasenia.isEmpty()) {
            Utils.showAlert("WARNING", "All fields are required");
            return;
        }

        Paciente paciente = new Paciente.Builder()
                .id(id)
                .nombre(nombre)
                .email(email)
                .telefono(telefono)
                .usuario(usuario)
                .contrasenia(contrasenia)
                .build();

        DataBase db = Clinica.getInstance().getDataBase();
        db.getPacientes().add(paciente);

        Utils.showAlert("VERIFIED", "Registration successful");
        goToLogin(event);
    }

}
