package app.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert;

public class UsuarioController {

    @FXML
    private void agregarLibro(){

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Agregar libro");
        alerta.setHeaderText(null);
        alerta.setContentText("Libro agregado correctamente");
        alerta.showAndWait();

    }

    @FXML
    private void borrarLibro(){

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Borrar libro");
        alerta.setHeaderText(null);
        alerta.setContentText("Libro eliminado");
        alerta.showAndWait();

    }

    @FXML
    private void pagarLibro(){

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Pago");
        alerta.setHeaderText(null);
        alerta.setContentText("Pago realizado correctamente");
        alerta.showAndWait();

    }

    @FXML
    private void cerrarSesion(ActionEvent event){

        try{

            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/app/view/login.fxml"));
            Scene scene = new Scene(loader.load());

            stage.setScene(scene);
            stage.setTitle("Login");

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}