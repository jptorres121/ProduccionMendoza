package app.controllers;

import app.database.BaseDatosSimulada;
import app.models.Obra;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.Node;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.Alert;

import javafx.scene.control.cell.PropertyValueFactory;

import javafx.stage.Stage;

import javafx.event.ActionEvent;

public class UsuarioController {

    @FXML
    private TableView<Obra> tablaDisponibles;

    @FXML
    private TableView<Obra> tablaMisLibros;

    @FXML
    private TableColumn<Obra,Integer> colId;

    @FXML
    private TableColumn<Obra,String> colTitulo;

    @FXML
    private TableColumn<Obra,String> colAutor;

    @FXML
    private TableColumn<Obra,Double> colPrecio;

    @FXML
    private TableColumn<Obra,Integer> colStock;

    @FXML
    private TableColumn<Obra,Integer> colId2;

    @FXML
    private TableColumn<Obra,String> colTitulo2;

    @FXML
    private TableColumn<Obra,String> colAutor2;

    @FXML
    private TableColumn<Obra,Double> colPrecio2;

    private ObservableList<Obra> obrasDisponibles = FXCollections.observableArrayList();
    private ObservableList<Obra> misLibros = FXCollections.observableArrayList();

    @FXML
    public void initialize(){

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colAutor.setCellValueFactory(new PropertyValueFactory<>("autor"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        colId2.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo2.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colAutor2.setCellValueFactory(new PropertyValueFactory<>("autor"));
        colPrecio2.setCellValueFactory(new PropertyValueFactory<>("precio"));

    }

    // MOSTRAR OBRAS DISPONIBLES
    @FXML
    private void mostrarDisponibles(){

        obrasDisponibles = FXCollections.observableArrayList(BaseDatosSimulada.getObras());

        tablaDisponibles.setItems(obrasDisponibles);

    }

    // AGREGAR OBRA A MIS LIBROS
    @FXML
    private void agregarObra(){

        Obra seleccionada = tablaDisponibles.getSelectionModel().getSelectedItem();

        if(seleccionada == null){

            alerta("Selecciona una obra primero");
            return;

        }

        misLibros.add(seleccionada);

        tablaMisLibros.setItems(misLibros);

        alerta("Libro agregado a Mis Libros");

    }

    // BORRAR DE MIS LIBROS
    @FXML
    private void borrarObra(){

        Obra seleccionada = tablaMisLibros.getSelectionModel().getSelectedItem();

        if(seleccionada == null){

            alerta("Selecciona un libro para eliminar");
            return;

        }

        misLibros.remove(seleccionada);

        tablaMisLibros.setItems(misLibros);

        alerta("Libro eliminado de Mis Libros");

    }

    private void alerta(String mensaje){

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sistema");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();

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