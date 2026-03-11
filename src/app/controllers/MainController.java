package app.controllers;

import app.models.Obra;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;

import javafx.scene.control.*;

import javafx.stage.Stage;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;

public class MainController {

    // TABLA
    @FXML private TableView<Obra> tablaObras;

    @FXML private TableColumn<Obra,String> colTitulo;
    @FXML private TableColumn<Obra,String> colAutor;
    @FXML private TableColumn<Obra,Double> colPrecio;
    @FXML private TableColumn<Obra,Integer> colStock;

    // CAMPOS DE TEXTO
    @FXML private TextField txtTitulo;
    @FXML private TextField txtAutor;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;

    // BUSQUEDA
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltro;

    // GRAFICA
    @FXML private BarChart<String,Number> graficaCompras;

    // LISTA DE OBRAS
    private ObservableList<Obra> listaObras = FXCollections.observableArrayList();

    // INICIALIZACION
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

        tablaObras.setItems(listaObras);

        generarDatosAutomaticos();
        generarGrafica();
    }

    // AGREGAR OBRA MANUALMENTE
    @FXML
    private void agregarObraManual(){

        try{

            String titulo = txtTitulo.getText();
            String autor = txtAutor.getText();

            double precio = Double.parseDouble(txtPrecio.getText());
            int stock = Integer.parseInt(txtStock.getText());

            Obra obra = new Obra(titulo,autor,precio,stock);

            listaObras.add(obra);

            generarGrafica();

            txtTitulo.clear();
            txtAutor.clear();
            txtPrecio.clear();
            txtStock.clear();

        }catch(Exception e){

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText("Error");
            alerta.setContentText("Verifique los datos ingresados");
            alerta.show();
        }
    }

    // GENERAR LIBROS AUTOMATICOS
    private void generarDatosAutomaticos(){

        listaObras.add(new Obra("Satanás","Mario Mendoza",45000,10));
        listaObras.add(new Obra("Akasha","Mario Mendoza",38000,8));
        listaObras.add(new Obra("Scorpio City","Mario Mendoza",42000,6));
        listaObras.add(new Obra("La melancolía de los feos","Mario Mendoza",39000,7));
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

    // ABRIR VENTANA OBRAS DISPONIBLES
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

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText("Error");
            alerta.setContentText("No se pudo abrir la ventana de obras disponibles");
            alerta.show();
        }
    }

    // ABRIR VENTANA MIS OBRAS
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

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setHeaderText("Error");
            alerta.setContentText("No se pudo abrir la ventana de mis obras");
            alerta.show();
        }
    }

    // CERRAR SESION
    @FXML
    private void cerrarSesion(){

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setHeaderText("Sesión");
        alerta.setContentText("Sesión cerrada correctamente");
        alerta.show();
    }

}