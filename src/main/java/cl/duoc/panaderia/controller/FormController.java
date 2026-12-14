package cl.duoc.panaderia.controller;


import cl.duoc.panaderia.dao.PersistenciaException;
import cl.duoc.panaderia.model.Categoria;
import cl.duoc.panaderia.model.Pan;
import cl.duoc.panaderia.model.Pastel;
import cl.duoc.panaderia.model.Producto;
import cl.duoc.panaderia.repository.ProductoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

    public class FormController {

        @FXML private Label lblTituloForm;
        @FXML private ComboBox<String> cmbTipo;
        @FXML private TextField txtCodigo;
        @FXML private TextField txtNombre;
        @FXML private ComboBox<Categoria> cmbCategoria;
        @FXML private ComboBox<String> cmbEstado;
        @FXML private TextField txtPrecioBase;
        @FXML private TextField txtStock;

        @FXML private Label lblPeso;
        @FXML private TextField txtPeso;
        @FXML private Label lblIndustrial;
        @FXML private CheckBox chkIndustrial;

        @FXML private Label lblPorcion;
        @FXML private ComboBox<Integer> cmbPorcion;
        @FXML private Label lblHorneado;
        @FXML private CheckBox chkHorneado;

        private final ProductoRepository repository = new ProductoRepository();
        private Producto productoEditar;

        @FXML
        public void initialize() {
            cmbTipo.getItems().addAll("Pan", "Pastel");
            cmbEstado.getItems().addAll("En preparación", "Disponible", "Agotado", "Retirado");
            cmbPorcion.getItems().addAll(1, 6, 12, 20, 30);

            try {
                cmbCategoria.getItems().setAll(repository.listarCategorias());
            } catch (PersistenciaException e) {
                mostrarError("Error al cargar categorías: " + e.getMessage());
            }

            cmbTipo.valueProperty().addListener((obs, viejo, nuevo) -> actualizarCamposPorTipo(nuevo));
            cmbTipo.setValue("Pan");
        }

        private void actualizarCamposPorTipo(String tipo) {
            boolean esPan = "Pan".equals(tipo);
            lblPeso.setVisible(esPan);
            lblPeso.setManaged(esPan);
            txtPeso.setVisible(esPan);
            txtPeso.setManaged(esPan);
            lblIndustrial.setVisible(esPan);
            lblIndustrial.setManaged(esPan);
            chkIndustrial.setVisible(esPan);
            chkIndustrial.setManaged(esPan);

            lblPorcion.setVisible(!esPan);
            lblPorcion.setManaged(!esPan);
            cmbPorcion.setVisible(!esPan);
            cmbPorcion.setManaged(!esPan);
            lblHorneado.setVisible(!esPan);
            lblHorneado.setManaged(!esPan);
            chkHorneado.setVisible(!esPan);
            chkHorneado.setManaged(!esPan);
        }

        public void setProductoEditar(Producto producto) {
            this.productoEditar = producto;
            if (producto == null) return;

            lblTituloForm.setText("Editar Producto");
            txtCodigo.setText(producto.getCodigo());
            txtCodigo.setDisable(true);
            txtNombre.setText(producto.getNombre());
            cmbEstado.setValue(producto.getEstado());
            txtPrecioBase.setText(String.valueOf(producto.getPrecioBase()));
            txtStock.setText(String.valueOf(producto.getStock()));

            for (Categoria c : cmbCategoria.getItems()) {
                if (c.getIdCategoria() == producto.getCategoria().getIdCategoria()) {
                    cmbCategoria.setValue(c);
                    break;
                }
            }

            if (producto instanceof Pan pan) {
                cmbTipo.setValue("Pan");
                cmbTipo.setDisable(true);
                txtPeso.setText(String.valueOf(pan.getPesoKilo()));
                chkIndustrial.setSelected(pan.isEsIndustrial());
            } else if (producto instanceof Pastel pastel) {
                cmbTipo.setValue("Pastel");
                cmbTipo.setDisable(true);
                cmbPorcion.setValue(pastel.getPorcion());
                chkHorneado.setSelected(pastel.isHorneado());
            }
        }

        @FXML
        private void onGuardar() {
            try {
                if (txtCodigo.getText().isBlank() || txtNombre.getText().isBlank()
                        || txtPrecioBase.getText().isBlank() || txtStock.getText().isBlank()
                        || cmbCategoria.getValue() == null || cmbEstado.getValue() == null) {
                    mostrarError("Todos los campos obligatorios deben estar completos.");
                    return;
                }

                int precioBase = Integer.parseInt(txtPrecioBase.getText().trim());
                int stock = Integer.parseInt(txtStock.getText().trim());
                Producto producto;

                if ("Pan".equals(cmbTipo.getValue())) {
                    if (txtPeso.getText().isBlank()) {
                        mostrarError("Debes ingresar el peso del pan.");
                        return;
                    }
                    double peso = Double.parseDouble(txtPeso.getText().trim());
                    producto = new Pan(txtCodigo.getText().trim(), txtNombre.getText().trim(),
                            cmbEstado.getValue(), precioBase, stock, cmbCategoria.getValue(),
                            peso, chkIndustrial.isSelected());
                } else {
                    if (cmbPorcion.getValue() == null) {
                        mostrarError("Debes seleccionar la cantidad de porciones.");
                        return;
                    }
                    producto = new Pastel(txtCodigo.getText().trim(), txtNombre.getText().trim(),
                            cmbEstado.getValue(), precioBase, stock, cmbCategoria.getValue(),
                            cmbPorcion.getValue(), chkHorneado.isSelected());
                }

                if (productoEditar == null) {
                    repository.registrar(producto);
                } else {
                    repository.actualizar(producto);
                }
                cerrarVentana();

            } catch (NumberFormatException e) {
                mostrarError("Precio, stock y peso deben ser valores numéricos válidos.");
            } catch (IllegalArgumentException | PersistenciaException e) {
                mostrarError(e.getMessage());
            }
        }

        @FXML
        private void onCancelar() {
            cerrarVentana();
        }

        private void cerrarVentana() {
            Stage stage = (Stage) txtCodigo.getScene().getWindow();
            stage.close();
        }

        private void mostrarError(String mensaje) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Validación / Error");
            alert.setHeaderText(null);
            alert.setContentText(mensaje);
            alert.showAndWait();
        }
    }
