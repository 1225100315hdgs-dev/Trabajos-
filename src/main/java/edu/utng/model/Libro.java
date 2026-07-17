package edu.utng.model;
import javafx.beans.property.*;

public class Libro {
    private final IntegerProperty id;
    private final StringProperty titulo;
    private final StringProperty autor;
    private final IntegerProperty anio;
    
    public Libro(String titulo, String autor, int anio) {
        this.id = new SimpleIntegerProperty(0);
        this.titulo = new SimpleStringProperty(titulo);
        this.autor = new SimpleStringProperty(autor);
        this.anio = new SimpleIntegerProperty(anio);
    }
    
    public Libro(int id, String titulo, String autor, int anio) {
        this.id = new SimpleIntegerProperty(id);
        this.titulo = new SimpleStringProperty(titulo);
        this.autor = new SimpleStringProperty(autor);
        this.anio = new SimpleIntegerProperty(anio);
    }
    
    public IntegerProperty idProperty() { return id; }
    public StringProperty tituloProperty() { return titulo; }
    public StringProperty autorProperty() { return autor; }
    public IntegerProperty anioProperty() { return anio; }
    
    public int getId() { return id.get(); }
    public String getTitulo() { return titulo.get(); }
    public String getAutor() { return autor.get(); }
    public int getAnio() { return anio.get(); }
    
    public void setTitulo(String t) { this.titulo.set(t); }
    public void setAutor(String a) { this.autor.set(a); }
    public void setAnio(int an) { this.anio.set(an); }
}
