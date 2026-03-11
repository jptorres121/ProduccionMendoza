package app.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField txtCorreo;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private void login() {

        String correo = txtCorreo.getText();
        String password = txtPassword.getText();

        if(correo.equals("admin") && password.equals("1234")){
            abrirSistema();
        }else{
            System.out.println("Credenciales incorrectas");
        }
    }

    private void abrirSistema(){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/app/view/vista.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) txtCorreo.getScene().getWindow();

            stage.setTitle("Sistema Mendoza");
            stage.setScene(scene);

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}