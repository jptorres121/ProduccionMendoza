package app.controllers;

import app.database.BaseDatosSimulada;
import app.models.Obra;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.Node;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;

import javafx.scene.control.*;

import javafx.stage.Stage;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

public class MainController {

    // TABLA
    @FXML
    private TableView<Obra> tablaObras;

    @FXML
    private TableColumn<Obra,String> colTitulo;

    @FXML
    private TableColumn<Obra,String> colAutor;

    @FXML
    private TableColumn<Obra,Double> colPrecio;

    @FXML
    private TableColumn<Obra,Integer> colStock;

    // CAMPOS
    @FXML
    private TextField txtTitulo;

    @FXML
    private TextField txtAutor;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtStock;

    // GRAFICA
    @FXML
    private BarChart<String,Number> graficaCompras;

    // LISTA
    private ObservableList<Obra> listaObras = FXCollections.observableArrayList();

    // INICIALIZAR
    @FXML
    public void initialize(){

        colTitulo.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTitulo()));

        colAutor.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getAutor()));

        colPrecio.setCellValueFactory(data ->
                new SimpleObjectProperty<>(data.getValue().getPrecio()));

        colStock.setCellValueFactory(data ->
                new SimpleObjectProperty<>(data.getValue().getStock()));

        // CARGAR DATOS
        listaObras.addAll(BaseDatosSimulada.getObras());

        tablaObras.setItems(listaObras);

        generarGrafica();
    }

    // AGREGAR OBRA
    @FXML
    private void agregarObraManual(){

        try{

            int id = BaseDatosSimulada.getObras().size() + 1;

            String titulo = txtTitulo.getText();
            String autor = txtAutor.getText();

            double precio = Double.parseDouble(txtPrecio.getText());
            int stock = Integer.parseInt(txtStock.getText());

            Obra obra = new Obra(id,titulo,autor,precio,stock);

            BaseDatosSimulada.getObras().add(obra);
            listaObras.add(obra);

            generarGrafica();

            txtTitulo.clear();
            txtAutor.clear();
            txtPrecio.clear();
            txtStock.clear();

        }catch(Exception e){

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText(null);
            alerta.setContentText("Datos inválidos");
            alerta.show();

        }
    }

    // GENERAR GRAFICA
    private void generarGrafica(){

        graficaCompras.getData().clear();

        XYChart.Series<String,Number> serie = new XYChart.Series<>();
        serie.setName("Compras");

        for(Obra obra : listaObras){

            int compras = (int)(Math.random()*20);

            serie.getData().add(
                    new XYChart.Data<>(obra.getTitulo(),compras)
            );
        }

        graficaCompras.getData().add(serie);
    }

    // ABRIR OBRAS DISPONIBLES
    @FXML
    private void abrirObrasDisponibles(){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/app/view/obras.fxml")
            );

            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Obras disponibles");
            stage.show();

        }catch(Exception e){

            e.printStackTrace();

        }
    }

    // ABRIR MIS OBRAS
    @FXML
    private void abrirMisObras(){

        try{

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/app/view/misObras.fxml")
            );

            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Mis obras");
            stage.show();

        }catch(Exception e){

            e.printStackTrace();

        }
    }

    // CERRAR SESION
    @FXML
    private void cerrarSesion(ActionEvent event) {

        try {

            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/app/view/login.fxml")
            );

            Scene scene = new Scene(loader.load());

            stage.setScene(scene);
            stage.setTitle("Login");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

}