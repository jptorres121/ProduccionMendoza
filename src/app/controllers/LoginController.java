package app.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class LoginController {

    @FXML
    private TextField txtCorreo;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private RadioButton rbUsuario;

    @FXML
    private RadioButton rbAdmin;

    @FXML
    private void ingresar(ActionEvent event) {

        try {

            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

            if(rbUsuario.isSelected()){

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/app/view/usuario.fxml"));
                Scene scene = new Scene(loader.load());
                stage.setScene(scene);
                stage.setTitle("Panel Usuario");

            }else{

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/app/view/vista.fxml"));
                Scene scene = new Scene(loader.load());
                stage.setScene(scene);
                stage.setTitle("Panel Administrador");

            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}