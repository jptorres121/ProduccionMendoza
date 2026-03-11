package app.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.Node;

import javafx.event.ActionEvent;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private void login(ActionEvent event) {

        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();

        if(usuario.equals("admin") && password.equals("1234")){

            try{

                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/app/view/vista.fxml")
                );

                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                stage.setTitle("Sistema de Obras");

                stage.show();

                ((Stage)((Node)event.getSource()).getScene().getWindow()).close();

            }catch(Exception e){

                e.printStackTrace();

            }

        }else{

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText("Error de acceso");
            alerta.setContentText("Usuario o contraseña incorrectos");
            alerta.show();

        }

    }

}