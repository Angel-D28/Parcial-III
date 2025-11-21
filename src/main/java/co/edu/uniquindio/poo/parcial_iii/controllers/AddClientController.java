package co.edu.uniquindio.poo.parcial_iii.controllers;

import co.edu.uniquindio.poo.parcial_iii.Model.Clinica;
import co.edu.uniquindio.poo.parcial_iii.Model.DataBase;
import co.edu.uniquindio.poo.parcial_iii.Model.Paciente;
import co.edu.uniquindio.poo.parcial_iii.Model.Utils.Utils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;

public class AddClientController {

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnCreateUser;

    @FXML
    private BorderPane rootPane;

    @FXML
    private TextField txtClientName;

    @FXML
    private TextField txtPhoneNumberUser;

    @FXML
    private PasswordField txtUserId;

    @FXML
    private PasswordField txtUserName;

    @FXML
    private PasswordField txtUserPassword;

    @FXML
    void cancelCreate(ActionEvent event) {

    }

    @FXML
    void createPaciente(ActionEvent event) {

        String nombre = txtClientName.getText();
        String telefono = txtPhoneNumberUser.getText();
        String id = txtUserId.getText();
        String usuario = txtUserName.getText();
        String contrasenia = txtUserPassword.getText();

        if (nombre.isEmpty() || telefono.isEmpty() || id.isEmpty() ||
                usuario.isEmpty() || contrasenia.isEmpty()) {

            Utils.showAlert("WARNING", "All fields are required");
            return;
        }

        Paciente paciente = new Paciente.Builder()
                .id(id)
                .nombre(nombre)
                .telefono(telefono)
                .usuario(usuario)
                .contrasenia(contrasenia)
                .build();

        // Guardarlo en la base de datos
        DataBase db = Clinica.getInstance().getDataBase();
        db.getPacientes().add(paciente);

        Utils.showAlert("VERIFIED", "Client created successfully");

        Utils.replaceScene(event, "clinicaDashboard.fxml", "Clinica Dashboard");
    }

}
