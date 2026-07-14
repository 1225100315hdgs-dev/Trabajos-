package edu.utng.controller;
import edu.utng.dao.LibroDAO;
import edu.utng.dao.impl.LibroDAOImpl;
import edu.utng.model.Libro;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class LibroController {
    @FXML private TextField txtTitulo;
    @FXML private TextField txtAutor;
    @FXML private TextField txtAnio;
    @FXML private TableView<Libro> tablaLibros;
    @FXML private TableColumn<Libro, Number> colId;
    @FXML private TableColumn<Libro, String> colTitulo;
    @FXML private TableColumn<Libro, String> colAutor;
    @FXML private TableColumn<Libro, Number> colAnio;
    
    private LibroDAO libroDAO;
    private ObservableList<Libro> listaLibros;
    private Libro libroSeleccionado;
    
    @FXML
    public void initialize() {
        libroDAO = new LibroDAOImpl();
        listaLibros = FXCollections.observableArrayList();
        
        colId.setCellValueFactory(cellData -> cellData.getValue().idProperty());
        colTitulo.setCellValueFactory(cellData -> cellData.getValue().tituloProperty());
        colAutor.setCellValueFactory(cellData -> cellData.getValue().autorProperty());
        colAnio.setCellValueFactory(cellData -> cellData.getValue().anioProperty());
        
        tablaLibros.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> seleccionarLibro(newValue)
        );
        cargarDatos();
    }
    
    private void cargarDatos() {
        listaLibros.clear();
        listaLibros.addAll(libroDAO.listar());
        tablaLibros.setItems(listaLibros);
    }
    
    @FXML
    public void guardarLibro() {
        String titulo = txtTitulo.getText();
        String autor = txtAutor.getText();
        int anio = Integer.parseInt(txtAnio.getText()); 
        
        Libro nuevoLibro = new Libro(titulo, autor, anio);
        libroDAO.insertar(nuevoLibro);
        cargarDatos();
        limpiarCampos();
    }
    
    @FXML
    public void modificarLibro() {
        if (libroSeleccionado != null) {
            String titulo = txtTitulo.getText();
            String autor = txtAutor.getText();
            int anio = Integer.parseInt(txtAnio.getText()); 
            
            libroSeleccionado.setTitulo(titulo);
            libroSeleccionado.setAutor(autor);
            libroSeleccionado.setAnio(anio);
            
            libroDAO.actualizar(libroSeleccionado);
            cargarDatos();
            limpiarCampos();
        }
    }
    
    @FXML
    public void eliminarLibro() {
        if (libroSeleccionado != null) {
            libroDAO.eliminar(libroSeleccionado.getId());
            cargarDatos();
            limpiarCampos();
        }
    }
    
    private void seleccionarLibro(Libro libro) {
        if (libro != null) {
            libroSeleccionado = libro;
            txtTitulo.setText(libro.getTitulo());
            txtAutor.setText(libro.getAutor());
            txtAnio.setText(String.valueOf(libro.getAnio()));
        }
    }
    
    @FXML
    public void limpiarCampos() {
        txtTitulo.clear();
        txtAutor.clear();
        txtAnio.clear();
        libroSeleccionado = null;
        tablaLibros.getSelectionModel().clearSelection();
    }
}
