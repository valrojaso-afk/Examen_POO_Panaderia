package cl.duoc.panaderia.controller;


import cl.duoc.panaderia.App;
import cl.duoc.panaderia.dao.PersistenciaException;
import cl.duoc.panaderia.model.Producto;
import cl.duoc.panaderia.repository.ProductoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

    public class MainController {

        @FXML private TextField txtBuscar;
        @FXML private TableView<Producto> tablaProductos;
        @FXML private TableColumn<Producto, String> colCodigo;
        @FXML private TableColumn<Producto, String> colTipo;
        @FXML private TableColumn<Producto, String> colNombre;
        @FXML private TableColumn<Producto, String> colCategoria;
        @FXML private TableColumn<Producto, String> colEstado;
        @FXML private TableColumn<Producto, String> colStock;
        @FXML private TableColumn<Producto, String> colPrecioFinal;
        @FXML private TableColumn<Producto, String> colDelivery;

        private final ProductoRepository repository = new ProductoRepository();
        private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();

        @FXML
        public void initialize() {
            configurarColumnas();
            configurarBuscador();
            cargarDatos();
        }

        private void configurarColumnas() {
            colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
            colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
            colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
            colCategoria.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategoria().getNombreCategoria()));
            colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
            colStock.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getStock())));
            colPrecioFinal.setCellValueFactory(c -> new SimpleStringProperty(String.format("$%.0f", c.getValue().calcularPrecioFinal())));
            colDelivery.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isDisponibleDelivery() ? "Sí" : "No"));
        }

        private void configurarBuscador() {
            FilteredList<Producto> filtrados = new FilteredList<>(listaProductos, p -> true);
            txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> {
                String filtro = (nuevo == null) ? "" : nuevo.toLowerCase().trim();
                filtrados.setPredicate(p -> filtro.isEmpty()
                        || p.getCodigo().toLowerCase().contains(filtro)
                        || p.getNombre().toLowerCase().contains(filtro)
                        || p.getCategoria().getNombreCategoria().toLowerCase().contains(filtro));
            });
            tablaProductos.setItems(filtrados);
        }

        private void cargarDatos() {
            try {
                listaProductos.setAll(repository.listarTodos());
            } catch (PersistenciaException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
            }
        }

        @FXML
        private void onNuevo() {
            abrirFormulario(null);
        }

        @FXML
        private void onEditar() {
            Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un producto de la tabla para editar.");
                return;
            }
            abrirFormulario(seleccionado);
        }

        @FXML
        private void onEliminar() {
            Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un producto de la tabla para eliminar.");
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Confirmar eliminación");
            confirm.setHeaderText("¿Eliminar " + seleccionado.getNombre() + " (" + seleccionado.getCodigo() + ")?");
            confirm.setContentText("Esta acción borrará el producto de Oracle.");

            Optional<ButtonType> res = confirm.showAndWait();
            if (res.isPresent() && res.get() == ButtonType.OK) {
                try {
                    repository.eliminar(seleccionado.getCodigo());
                    cargarDatos();
                } catch (PersistenciaException e) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
                }
            }
        }

        private void abrirFormulario(Producto productoEditar) {
            try {
                FXMLLoader loader = new FXMLLoader(App.class.getResource("view/form-view.fxml"));
                Scene scene = new Scene(loader.load());
                FormController controller = loader.getController();
                controller.setProductoEditar(productoEditar);

                Stage modal = new Stage();
                modal.setTitle(productoEditar == null ? "Registrar Nuevo Producto" : "Editar Producto");
                modal.initModality(Modality.APPLICATION_MODAL);
                modal.setScene(scene);
                modal.showAndWait();

                cargarDatos();
            } catch (IOException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error de Vista", "No se pudo abrir el formulario: " + e.getMessage());
            }
        }

        private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
            Alert alert = new Alert(tipo);
            alert.setTitle(titulo);
            alert.setHeaderText(null);
            alert.setContentText(mensaje);
            alert.showAndWait();
        }
    }
